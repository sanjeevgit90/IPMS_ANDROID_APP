package com.aurionpro.gsg_ipms.ui.graph;

import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator;
import com.aurionpro.gsg_ipms.model.dashboard.DataOfInfectedPeopleAirportResultDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailsResultDto;
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode;
import com.aurionpro.gsg_ipms.ui.BaseFragment;
import com.aurionpro.gsg_ipms.ui.graph.custom.MyMarkerView;
import com.aurionpro.gsg_ipms.utility.Utility;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.LargeValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A simple {@link Fragment} subclass.
 * Activities that contain this fragment must implement the
 * {@link BarGraphFragment.OnFragmentInteractionListener} interface
 * to handle interaction events.
 * Use the {@link BarGraphFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class BarGraphFragment extends BaseFragment implements SeekBar.OnSeekBarChangeListener {
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private OnFragmentInteractionListener mListener;

    private BarChart chart;
    private SeekBar seekBarX, seekBarY;
    private TextView tvX, tvY;
    private String[] mMonths = null;

    public BarGraphFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment BarGraphFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static BarGraphFragment newInstance(String param1, String param2) {
        BarGraphFragment fragment = new BarGraphFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_bar_graph, container, false);
        initView(view);
        return view;
    }

    private void initView(View view){
        tvX = view.findViewById(R.id.tvXMax);
        tvY = view.findViewById(R.id.tvYMax);
        gson_data();
        seekBarX = view.findViewById(R.id.seekBar1);
        seekBarX.setOnSeekBarChangeListener(this);

        seekBarY = view.findViewById(R.id.seekBar2);
        seekBarY.setOnSeekBarChangeListener(this);

        chart = view.findViewById(R.id.chart1);

        chart.getDescription().setEnabled(false);

        // if more than 60 entries are displayed in the chart, no values will be
        // drawn
        chart.setMaxVisibleValueCount(60);

        // scaling can now only be done on x- and y-axis separately
        chart.setPinchZoom(true);
        chart.setScaleEnabled(true);

        chart.setDrawBarShadow(false);
        chart.setDrawGridBackground(false);

        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(.85f);
        xAxis.setCenterAxisLabels(true);
        //xAxis.mEntryCount =3;
        xAxis.setAvoidFirstLastClipping(true);
      //  xAxis.setLabelRotationAngle(-90);
       /* xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                // return String.valueOf((int) value);
                return mMonths[(int) value % mMonths.length];
            }
        });*/
      /*  xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                // return String.valueOf((int) value);
                return mMonths[(int) value % mMonths.length];
            }
        });*/
        xAxis.setDrawGridLines(false);

        chart.getAxisLeft().setDrawGridLines(false);


        // create marker to display box when values are selected
        MyMarkerView mv = new MyMarkerView(getActivity(), R.layout.custom_marker_view);

        // Set the marker to the chart
        mv.setChartView(chart);
        chart.setMarker(mv);


        // setting data
        seekBarX.setProgress(10);
        seekBarY.setProgress(100);

        // add a nice and smooth animation
        chart.animateY(1500);

        //chart.getLegend().setEnabled(true);
        Legend l = chart.getLegend();
        l.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
        l.setHorizontalAlignment(Legend.LegendHorizontalAlignment.RIGHT);
        l.setOrientation(Legend.LegendOrientation.VERTICAL);
        l.setDrawInside(true);
        l.setTypeface(tfLight);
        l.setYOffset(0f);
        l.setXOffset(10f);
        l.setYEntrySpace(0f);
        l.setTextSize(8f);
        l.setEnabled(true);



    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
      //  initView(view);
        JSONObject jsonObject = new JSONObject();
       // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET,getActivity() , ApiRequestReferralCode.getDataOfInfectedPeopleAirportWise, jsonObject, onFragmentCommunicator, getFragmentManager());

    }

    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }

  /*  @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            mListener = (OnFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragmentInteractionListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }*/

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        tvX.setText(String.valueOf(seekBarX.getProgress()));
        tvY.setText(String.valueOf(seekBarY.getProgress()));


       /* for (int i = 0; i < seekBarX.getProgress(); i++) {
            float multi = (seekBarY.getProgress() + 1);
            float val = (float) (Math.random() * multi) + multi / 3;
            values.add(new BarEntry(i, val));
        }*/

    }

    private void setData(List<DataOfInfectedPeopleAirportResultDto> data1){
        ArrayList<BarEntry> values = new ArrayList<>();
        int j=0;
        String  airportName ="";


        mMonths = new String[data1.size()];
        for (int i=0;i<data1.size();i++) {
            System.out.println(i + ": " + data1.get(i).getCount());
            values.add(new BarEntry((i+1), data1.get(i).getCount()));
            mMonths[i] =data1.get(i).getLocationName();
            //if(i==(data1.size()-1){}
            airportName =data1.get(i).getLocationName()+",\n";
        }

        BarDataSet set1;

        if (chart.getData() != null &&
                chart.getData().getDataSetCount() > 0) {
            set1 = (BarDataSet) chart.getData().getDataSetByIndex(0);
            set1.setValues(values);
            chart.getData().notifyDataChanged();
            chart.notifyDataSetChanged();
        } else {
            set1 = new BarDataSet(values, airportName);
            set1.setColors(ColorTemplate.VORDIPLOM_COLORS);
            set1.setDrawValues(true);
            ArrayList<IBarDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1);
            BarData data = new BarData(dataSets);
            chart.setData(data);
            chart.setFitBars(true);
        }

        chart.invalidate();
    }

    private void setData1(List<DataOfInfectedPeopleAirportResultDto> data1){
       Map <String,ArrayList<BarEntry>> stringArrayListMap = new HashMap<String,ArrayList<BarEntry>>();
        int j=0;
        String  airportName ="";


        mMonths = new String[data1.size()];
        for (int i=0;i<data1.size();i++) {
            ArrayList<BarEntry> values = new ArrayList<>();
            values.add(new BarEntry((i+1), data1.get(i).getCount()));
            stringArrayListMap.put("values"+i,values);
            System.out.println(i + ": " + data1.get(i).getCount());

            mMonths[i] =data1.get(i).getLocationName();
            //if(i==(data1.size()-1){}
           /// airportName =data1.get(i).getLocationName()+",\n";
        }
        BarDataSet set1, set2, set3, set4,set5;
       // BarDataSet set1;
        List<BarDataSet> barsetlist = new ArrayList<>();
        ArrayList<IBarDataSet> dataSets = new ArrayList<>();
        if (chart.getData() != null &&
                chart.getData().getDataSetCount() > 0) {

            for(int i=0;i<stringArrayListMap.size();i++) {
                barsetlist.add(i, (BarDataSet) chart.getData().getDataSetByIndex(i));
                barsetlist.get(i).setValues(stringArrayListMap.get("values"+i));
            }
            chart.getData().notifyDataChanged();
            chart.notifyDataSetChanged();
        } else {
            for(int i=0;i<stringArrayListMap.size();i++) {
                barsetlist.add(i, new BarDataSet(stringArrayListMap.get("values"+i), mMonths[i]));

                barsetlist.get(i).setColor(Color.rgb(Utility.generateRandomNo(40,200), Utility.generateRandomNo(90,255), Utility.generateRandomNo(0,255)));
                dataSets.add(barsetlist.get(i));
            }
            // create 4 DataSets
            BarData data = new BarData(dataSets);
            data.setValueFormatter(new LargeValueFormatter());
            data.setValueTypeface(tfLight);

            chart.setData(data);
            chart.setFitBars(true);
        }

        chart.invalidate();
    }



    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }

    /**
     * This interface must be implemented by activities that contain this
     * fragment to allow an interaction in this fragment to be communicated
     * to the activity and potentially other fragments contained in that
     * activity.
     * <p>
     * See the Android Training lesson <a href=
     * "http://developer.android.com/training/basics/fragments/communicating.html"
     * >Communicating with Other Fragments</a> for more information.
     */
    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }
    private void gson_data()  {
        String data = "{\n" +
                "    \"searchResults\": [\n" +
                "        {\n" +
                "            \"id\": \"03ca13e7-516a-4d62-a67b-ec8bc165c96a\",\n" +
                "            \"travellerName\": \"Sanjeev Gupta\",\n" +
                "            \"travellerAge\": 29,\n" +
                "            \"travellerAddress\": \"Rabale, Mumbai\",\n" +
                "            \"travellerCountryOfOrgin\": \"India\",\n" +
                "            \"travellingSource\": \"Italy\",\n" +
                "            \"travellingDestination\": \"KKC\",\n" +
                "            \"travellingStartDate\": 1584603391115,\n" +
                "            \"pnrNumber\": \"8754644\",\n" +
                "            \"travellerFlightNumber\": \"GH-7664\",\n" +
                "            \"travellerArrivalDate\": 1584964355634,\n" +
                "            \"travellerBodyTemp\": 36,\n" +
                "            \"createdDate\": 1584964355634,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"55fe0ae0-9cb1-4073-b7cd-5085e9ddd495\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 29,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"KKC\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584969303799,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584969303799,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"6f8d0299-a1fc-4e6c-9845-f9cbda26375e\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584969430937,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584969430937,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"505396dd-f8ef-4d88-95e7-ed5323d1c09c\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584969455894,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584969455894,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"59a560d1-6d73-4f6b-9411-6e16a82de8b1\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584970474005,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584970474005,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"bc844157-d7dd-4a24-929a-cbf293e5016d\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584975002136,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584975002136,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"160a9b06-9bee-4d0c-8de3-09c388230000\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584975726501,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584975726501,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"717e4368-2f1c-4ce5-bf08-8c9e1392598b\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584975912141,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584975912141,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"322962c0-8542-4b37-b751-9c164440dbe0\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 5,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"0426 \",\n" +
                "            \"travellerArrivalDate\": 1584977401369,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1584977401369,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"7f61a1af-a216-4d72-b7ff-2c6919f871aa\",\n" +
                "            \"travellerName\": \"RAVINDRA SINGH\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"IND\",\n" +
                "            \"travellingSource\": \"BOM\",\n" +
                "            \"travellingDestination\": \"DEL\",\n" +
                "            \"travellingStartDate\": 199,\n" +
                "            \"pnrNumber\": \"YQ8SP5 \",\n" +
                "            \"travellerFlightNumber\": \"0940 \",\n" +
                "            \"travellerArrivalDate\": 1585029139903,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1585029139903,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"847d2e20-6512-43f7-b136-9be588c4cfc5\",\n" +
                "            \"travellerName\": \"JITENDRA DUBEY\",\n" +
                "            \"travellerAge\": 25,\n" +
                "            \"travellerAddress\": \"CHINA\",\n" +
                "            \"travellerCountryOfOrgin\": \"CHINA\",\n" +
                "            \"travellingSource\": \"BOM\",\n" +
                "            \"travellingDestination\": \"DEL\",\n" +
                "            \"travellingStartDate\": 199,\n" +
                "            \"pnrNumber\": \"YQ8SP5 \",\n" +
                "            \"travellerFlightNumber\": \"0940 \",\n" +
                "            \"travellerArrivalDate\": 1585065472703,\n" +
                "            \"travellerBodyTemp\": 29,\n" +
                "            \"createdDate\": 1585065472703,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"b9dc892f-046f-4792-9a05-ff699ab28f20\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 0,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"India\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 1357410600000,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"SQ  0426 \",\n" +
                "            \"travellerArrivalDate\": 1585142881744,\n" +
                "            \"travellerBodyTemp\": 1000,\n" +
                "            \"createdDate\": 1585142881744,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"0a60e002-c072-4036-bab3-24da61f81363\",\n" +
                "            \"travellerName\": \"SHARVIL VARMA\",\n" +
                "            \"travellerAge\": 0,\n" +
                "            \"travellerAddress\": \"ITALTY\",\n" +
                "            \"travellerCountryOfOrgin\": \"India\",\n" +
                "            \"travellingSource\": \"SIN\",\n" +
                "            \"travellingDestination\": \"BOM\",\n" +
                "            \"travellingStartDate\": 1357410600000,\n" +
                "            \"pnrNumber\": \"NLGN6P \",\n" +
                "            \"travellerFlightNumber\": \"SQ  0426 \",\n" +
                "            \"travellerArrivalDate\": 1585145916152,\n" +
                "            \"travellerBodyTemp\": 200,\n" +
                "            \"createdDate\": 1585145916152,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"4f9e3e73-675e-429d-9e17-2079e53bd48e\",\n" +
                "            \"travellerName\": \"RAVINDRA SINGH\",\n" +
                "            \"travellerAge\": 0,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"India\",\n" +
                "            \"travellingSource\": \"BOM\",\n" +
                "            \"travellingDestination\": \"DEL\",\n" +
                "            \"travellingStartDate\": 1374172200000,\n" +
                "            \"pnrNumber\": \"YQ8SP5 \",\n" +
                "            \"travellerFlightNumber\": \"UK  0940 \",\n" +
                "            \"travellerArrivalDate\": 1585153714216,\n" +
                "            \"travellerBodyTemp\": 101,\n" +
                "            \"createdDate\": 1585153714216,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"yogesh.songadkar@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"f685e593-f39a-41d5-b8cd-c14a402bc42a\",\n" +
                "            \"travellerName\": \"VIVEK JAIN\",\n" +
                "            \"travellerAge\": 0,\n" +
                "            \"travellerAddress\": \"CHINA\",\n" +
                "            \"travellerCountryOfOrgin\": \"CHINA\",\n" +
                "            \"travellingSource\": \"BOM\",\n" +
                "            \"travellingDestination\": \"JAI\",\n" +
                "            \"travellingStartDate\": 1362767400000,\n" +
                "            \"pnrNumber\": \"Y8QCYV \",\n" +
                "            \"travellerFlightNumber\": \"SG  6236 \",\n" +
                "            \"travellerArrivalDate\": 1585159243594,\n" +
                "            \"travellerBodyTemp\": 100,\n" +
                "            \"createdDate\": 1585159243594,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"yogesh.songadkar@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"id\": \"967cb1d1-1f80-4ca3-935c-cb53dbe1cb96\",\n" +
                "            \"travellerName\": \"Atikah Masood\",\n" +
                "            \"travellerAge\": 0,\n" +
                "            \"travellerAddress\": \"INDIA\",\n" +
                "            \"travellerCountryOfOrgin\": \"ITALY\",\n" +
                "            \"travellingSource\": \"DMK\",\n" +
                "            \"travellingDestination\": \"KKC\",\n" +
                "            \"travellingStartDate\": 1366569000000,\n" +
                "            \"pnrNumber\": \"CNYJXC \",\n" +
                "            \"travellerFlightNumber\": \"FD  3250 \",\n" +
                "            \"travellerArrivalDate\": 1585201694484,\n" +
                "            \"travellerBodyTemp\": 123,\n" +
                "            \"createdDate\": 1585201694484,\n" +
                "            \"lastUpdatedBy\": null,\n" +
                "            \"lastUpdated\": null,\n" +
                "            \"createdBy\": \"jayati.mehta@aurionpro.com\",\n" +
                "            \"countrySensitivityLevel\": \"2\"\n" +
                "        }\n" +
                "    ],\n" +
                "    \"count\": 16\n" +
                "}";

        Gson gson = new Gson();
        TravellerDetailDto travellerDetailDto = gson.fromJson(String.valueOf(data), TravellerDetailDto.class);
        List<TravellerDetailsResultDto> travellerDetailsResultDtos =travellerDetailDto.getSearchResults();

        HashMap<String,Integer> stringHashMap = new HashMap<>();
        list = new ArrayList<>() ;

        for(int i=0;i<travellerDetailsResultDtos.size();i++){
            // stringHashMap.put(travellerDetailsResultDtos.get(i).getTravellerCountryOfOrgin(),"")
            list.add(travellerDetailsResultDtos.get(i).getTravellingDestination());
        }

        // List<String> list = Arrays.asList("B", "A", "A", "C", "B", "A");

        distinct = new HashSet<String>(list);
        for (String s: distinct) {
            System.out.println(s + ": " + Collections.frequency(list, s));
        }



    }
    Set<String> distinct;
    List<String> list;

    OnFragmentCommunicator onFragmentCommunicator = new OnFragmentCommunicator() {

        @Override
        public void OnCommunicator(ApiRequestReferralCode api, String response_info, JSONArray jsonArray, JSONObject jobject) {

            switch (api) {

                /*case getDataOfInfectedPeopleAirportWise:

                    Utility.hideOverlay(getFragmentManager());
                    try {
                        if (jobject.has("count")) {

                            String sData = "{\n" +
                                    "\"searchResults\": [\n" +
                                    "  {\n" +
                                    "\"locationName\": \"BOM\",\n" +
                                    "\"count\": 25\n" +
                                    "},\n" +
                                    "  {\n" +
                                    "\"locationName\": \"DEL\",\n" +
                                    "\"count\":10\n" +
                                    "},\n" +
                                    "  {\n" +
                                    "\"locationName\": \"SIN\",\n" +
                                    "\"count\": 50\n" +
                                    "}\n" +
                                    "],\n" +
                                    "\"count\": 3\n" +
                                    "}  ";
                            Gson gson = new Gson();
                            DataOfInfectedPeopleAirportDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(*//*sData*//*jobject), DataOfInfectedPeopleAirportDto.class);
                            List<DataOfInfectedPeopleAirportResultDto> data = dataOfInfectedPeopleperdayDto.getSearchResults();

                            setData1(data);
                        } else {

                        }
                    }
                    catch (NumberFormatException e){

                    }
                    catch (JsonIOException e) {
                        Utility.hideOverlay(getFragmentManager());
                    } *//*catch (JSONException e) {
                        e.printStackTrace();
                    }*//*
                    break;*/
            }
        }

        ///Error
        @Override
        public void OnComminicateErrorListner(ApiRequestReferralCode api, JSONObject error,String response_info) {
            try {
              //  JSONObject jsonObject1 = new JSONObject(error);
                if(error.getString("Message").contains("The Token has expired")){
                    Utility.showToastOverlay(getActivity().getSupportFragmentManager(), error.getString("Message")+"!please Login Again!", R.mipmap.error_icon);
                    //loginActivity
                }
                else{
                    Utility.showToastOverlay(getActivity().getSupportFragmentManager(), error.toString(), R.mipmap.error_icon);
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }

        }
    };
}
