package com.gonakli.railHub.ADAPTERS;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gonakli.railHub.Pojo_Classes.API_Response_Train_Tracking;
import com.gonakli.railHub.Pojo_Classes.Train_Schedule_Station_Structure;
import com.gonakli.railHub.Pojo_Classes.Train_Schedule_Structure;
import com.gonakli.railHub.Pojo_Classes.Train_Tracking_Structure;
import com.gonakli.railHub.R;
import com.gonakli.railHub.Utility.DateAndTimeRelated.Time_Converter;
import com.gonakli.railHub.Utility.DateAndTimeRelated.Time_Tense;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Train_Tracking_Recycler_View_Adapter extends RecyclerView.Adapter<Train_Tracking_Recycler_View_Adapter.myViewHolder> {

    Context context;
    String fromStationCode, toStationCode;

    Train_Schedule_Structure trainData;
    Train_Tracking_Structure trainLocationData;
    ArrayList<Train_Schedule_Station_Structure> arrTrainStations;
    private final SharedPreferences mySharedPref;


    public Train_Tracking_Recycler_View_Adapter(Context context, Train_Schedule_Structure trainData, String fromStationCode, String toStationCode) {
        this.context = context;
        this.trainData = trainData;
        arrTrainStations = trainData.getStationList();
        this.fromStationCode = fromStationCode;
        this.toStationCode = toStationCode;
        mySharedPref = context.getSharedPreferences("application_time_format", Context.MODE_PRIVATE);
    }

    public Train_Tracking_Recycler_View_Adapter(Context context, Train_Schedule_Structure trainData) {
        this.context = context;
        this.trainData = trainData;
        arrTrainStations = trainData.getStationList();
        mySharedPref = context.getSharedPreferences("application_time_format", Context.MODE_PRIVATE);

    }

    @NonNull
    @Override
    public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.live_train_tracking_recycler_view_layout, parent, false);
        return new myViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull myViewHolder holder, int position) {
        String fromStCode = arrTrainStations.get(position).getStationCode();
        String toStCode = arrTrainStations.get(position).getStationCode();
        holder.trainStationName.setTextColor(ContextCompat.getColor(context, R.color.card_text_primary));
        if (fromStationCode != null && fromStationCode.equalsIgnoreCase(fromStCode)) {
            holder.itemView.setBackgroundColor(Color.parseColor("#5C7D11"));
        } else if (toStationCode != null && toStationCode.equalsIgnoreCase(toStCode)) {
            holder.itemView.setBackgroundColor(Color.parseColor("#ED4F34"));
        } else {
            holder.itemView.setBackgroundColor(ContextCompat.getColor(context, R.color.card_background));
        }
//        new Thread(()->{
        set_Train_Icon(holder, position);
//        }).start();


        String stName = arrTrainStations.get(position).getStationName();

        String arrAt = arrTrainStations.get(position).getArrivalTime();
        String depAt = arrTrainStations.get(position).getDepartureTime();
        arrAt = this.myTimeConverter(arrAt);
        depAt = this.myTimeConverter(depAt);

        String actualArrAt = arrTrainStations.get(position).getActualArrivalTime();
        String actualDepAt = arrTrainStations.get(position).getActualDepartureTime();
        String distanceTrav = arrTrainStations.get(position).getDistance();
        String platformAt = null;
        if (arrTrainStations.get(position).getPlatform() != null) {
            platformAt = arrTrainStations.get(position).getPlatform();
        }
        String stLat = arrTrainStations.get(position).getStnLat();
        String stLng = arrTrainStations.get(position).getStnLng();

        Log.d("testingRecycler", "onBindViewHolder: " + stName + " " + stLat + " " + stLng + " " + distanceTrav);
        holder.trainStationName.setText(stName);
        holder.trainArrivalAt.setText(arrAt);
        holder.trainDepartureAt.setText(depAt);
        holder.trainDistanceTravelled.setText(distanceTrav);
        if (actualArrAt != null && !actualArrAt.isEmpty()) {
            actualArrAt = this.myTimeConverter(apiResponseTimeIn24Hour(actualArrAt));
            holder.trainActualArrivalAt.setText(actualArrAt);
        } else {
            holder.trainActualArrivalAt.setText("--");
        }
        if (actualDepAt != null && !actualDepAt.isEmpty()) {
            actualDepAt = this.myTimeConverter(apiResponseTimeIn24Hour(actualDepAt));
            holder.trainActualDepartureAt.setText(actualDepAt);
        } else {
            holder.trainActualDepartureAt.setText("--");
        }

        if (platformAt != null) {
            holder.trainPlatformNo.setText("PF :- " + platformAt);
        }

        holder.stationOnMap.setOnClickListener(v -> {
            try {
                String uri = "geo:" + stLat + "," + stLng + "?q=" + stLat + "," + stLng;
                Intent iMaps = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                iMaps.setPackage("com.google.android.apps.maps");
                context.startActivity(iMaps);
            } catch (ActivityNotFoundException e) {
                String uri = "https://www.google.com/maps/search/?api=1&query=" + stLat + "," + stLng;
                Intent iBrowser = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                context.startActivity(iBrowser);
            }
        });
        if (!arrAt.isEmpty() && !arrAt.equalsIgnoreCase("--") && actualArrAt != null && !actualArrAt.isEmpty()) {
            customize_Train_Time_On_UI(arrAt, actualArrAt, holder, "ARRIVAL");
        } else {
            holder.trainActualArrivalAt.setTextColor(context.getColor(R.color.card_text_primary));
        }
        if (!depAt.isEmpty() && !depAt.equalsIgnoreCase("--") && actualDepAt != null && !actualDepAt.isEmpty()) {
            customize_Train_Time_On_UI(depAt, actualDepAt, holder, "DEPARTURE");
        } else {
            holder.trainActualDepartureAt.setTextColor(context.getColor(R.color.card_text_primary));
        }

    }

    private void customize_Train_Time_On_UI(String scheduleTime, String actualTime, myViewHolder holder, String type) {
        int currentTimeFormatSelected = this.getCurrentTimeFormat();
        int res = Time_Tense.check_Train_Time_Tense(scheduleTime, actualTime, currentTimeFormatSelected);

        if (type.equalsIgnoreCase("ARRIVAL")) {
            if (res == -1) {
                holder.trainActualArrivalAt.setTextColor(Color.GREEN);
            } else if (res == 0) {
                holder.trainActualArrivalAt.setTextColor(context.getColor(R.color.card_text_primary));
            } else if (res == 1) {
                holder.trainActualArrivalAt.setTextColor(Color.RED);
            }
        } else if (type.equalsIgnoreCase("DEPARTURE")) {
            if (res == -1) {
                holder.trainActualDepartureAt.setTextColor(Color.GREEN);
            } else if (res == 0) {
                holder.trainActualDepartureAt.setTextColor(context.getColor(R.color.card_text_primary));
            } else if (res == 1) {
                holder.trainActualDepartureAt.setTextColor(Color.RED);
            }
        }

    }

    @Override
    public int getItemCount() {
        return arrTrainStations.size();
    }

    class myViewHolder extends RecyclerView.ViewHolder {
        TextView trainStationName, trainArrivalAt, trainDepartureAt;
        TextView trainActualArrivalAt, trainActualDepartureAt, trainDistanceTravelled, trainPlatformNo;
        ImageButton stationOnMap;
        ImageView liveTrainIcon;

        public myViewHolder(@NonNull View itemView) {
            super(itemView);

            trainStationName = itemView.findViewById(R.id.trainStationName);
            trainArrivalAt = itemView.findViewById(R.id.trainArrivalAt);
            trainDepartureAt = itemView.findViewById(R.id.trainDepartureAt);
            trainActualArrivalAt = itemView.findViewById(R.id.trainActualArrivalAt);
            trainActualDepartureAt = itemView.findViewById(R.id.trainActualDepartureAt);
            trainDistanceTravelled = itemView.findViewById(R.id.trainDistanceTravelled);
            trainPlatformNo = itemView.findViewById(R.id.trainPlatformNo);
            stationOnMap = itemView.findViewById(R.id.stationOnMap);
            liveTrainIcon = itemView.findViewById(R.id.liveTrainIcon);
        }
    }

    private void set_Train_Icon(myViewHolder holder, int position) {
        if (trainLocationData != null) {
            Log.d("bbc", "set_Train_Icon: " + trainLocationData.getStatusMessage());

            if (trainLocationData.getCurrentStation() != null) {
                // Case 1: Train station par khadi hai
                if (arrTrainStations.get(position).getStationCode().equals(trainLocationData.getCurrentStation().getStationCode())) {

                    holder.liveTrainIcon.setVisibility(View.VISIBLE);
                    holder.liveTrainIcon.setTranslationY(0f);
                    holder.itemView.setTranslationZ(1f); // Top priority layer
                } else {
                    resetTrainIconState(holder);
                }
            } else if (trainLocationData.isOnRoute() && trainLocationData.getPreviousStation() != null) {
                // Case 2: Train raste me hai (Moving between stations)
                if (arrTrainStations.get(position).getStationCode().equals(trainLocationData.getPreviousStation().getStationCode())) {

                    holder.liveTrainIcon.setVisibility(View.VISIBLE);
                    holder.itemView.setTranslationZ(1f); // Pure row ko agle rows ke upar laata hai

                    // post() ensure karta hai ki height 0 na mile
                    holder.itemView.post(() -> {
                        int rowHeight = holder.itemView.getHeight();
                        float fraction = (float) (trainLocationData.getStationCoveredPercentage() / 100.0f);
                        holder.liveTrainIcon.setTranslationY(fraction * rowHeight);
                    });
                } else {
                    resetTrainIconState(holder);
                }
            } else {
                resetTrainIconState(holder);
            }
        } else {
            // Fallback / Initial State
            if (arrTrainStations != null && !arrTrainStations.isEmpty() && position == 0) {
                holder.liveTrainIcon.setVisibility(View.VISIBLE);
                holder.liveTrainIcon.setTranslationY(0f);
                holder.itemView.setTranslationZ(1f);
            } else {
                resetTrainIconState(holder);
            }
        }
    }

    // Reset method taaki recycled views me bug na aaye
    private void resetTrainIconState(myViewHolder holder) {
        holder.liveTrainIcon.setVisibility(View.GONE);
        holder.liveTrainIcon.setTranslationY(0f);
        holder.itemView.setTranslationZ(0f); // Normal layer par wapas
    }

    public void updateAdapter(Train_Tracking_Structure trainLocationData) {
//        new Thread(() ->{
        this.trainLocationData = trainLocationData;
//        ((Activity) context).runOnUiThread(() -> {
        notifyDataSetChanged();
//        });
//        }).start();

    }

    public void APi_Adapter_Update(Train_Tracking_Structure trainLocationData, ArrayList<API_Response_Train_Tracking> apiRes) {
//        new Thread(() -> {
        this.trainLocationData = trainLocationData;
        for (Train_Schedule_Station_Structure st : this.arrTrainStations) {
            for (API_Response_Train_Tracking obj : apiRes) {
                if (st.getStationCode().equals(obj.getStationCode())) {
                    st.setPlatform(obj.getPlatform());
                    st.setActualArrivalTime(obj.getActualArrival());
                    st.setActualDepartureTime(obj.getActualDeparture());
                }
            }
        }
//            ((Activity) context).runOnUiThread(() -> {
        notifyDataSetChanged();
//            });

//        }).start();

    }

    private String apiResponseTimeIn24Hour(String apiTime) {

        // Parse input string as OffsetDateTime
        OffsetDateTime odt = OffsetDateTime.parse(apiTime);

        // Convert to LocalDateTime
        LocalDateTime ldt = odt.toLocalDateTime();

        // Define formatter for 24-hour format with AM/PM
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        // Format output
        return ldt.format(formatter);
    }

    private String myTimeConverter(String time) {
        int value = mySharedPref.getInt("timeFormat", 12);
        if (value == 12) {
            return Time_Converter.getTimeIn12HourFormat(time);
        } else {
            return Time_Converter.getTimeIn24HoursFormat(time);
        }
    }
    private int getCurrentTimeFormat(){
        return mySharedPref.getInt("timeFormat", 12);
    }
}
