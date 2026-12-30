package com.aurionpro.gsg_ipms.ui.graph;

import android.content.Context;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator;
import com.aurionpro.gsg_ipms.model.dashboard.CountResultDto;
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode;
import com.aurionpro.gsg_ipms.ui.BaseFragment;
import com.aurionpro.gsg_ipms.ui.graph.custom.XYMarkerView;
import com.aurionpro.gsg_ipms.utility.Utility;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.Utils;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class LineGraphFragment extends BaseFragment implements SeekBar.OnSeekBarChangeListener, OnChartValueSelectedListener {

    private TextView txt_total_reg_count;
    private TextView txt_bu_count;
    private TextView txt_team_count;
    private ProgressBar progressBar;
    private  SwipeRefreshLayout swipeRefreshLayout;
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private OnFragmentInteractionListener mListener;

    private String[] mMonths = null;
    private String[] line_name =null;
    private String[] bar_mMonths = null;
    private String[] bar_name = null;
    private LineChart chart;
    private BarChart bar_chart;
    // private SeekBar seekBarX, seekBarY;
    //private TextView tvX, tvY;
    private YAxis yAxis, bar_yAxis;
    private XAxis xAxis, bar_xAxis;
    private RadioGroup radioGroup1;
    private RadioButton radio_begin, radio_month, radio_week;
    private Context context;
    private Animation bouce = null;
    public LineGraphFragment() {
        // Required empty public constructor
    }

    public static LineGraphFragment newInstance(String param1, String param2) {
        LineGraphFragment fragment = new LineGraphFragment();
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
        bouce = AnimationUtils.loadAnimation(getActivity(), R.anim.grow_from_top);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.line_fragment_graph, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        context = getActivity();
        initView(view);
    }


    /*private void setBuBarGraph(List<CountResultDto> data1) {
        Map<String, ArrayList<BarEntry>> stringArrayListMap = new HashMap<String, ArrayList<BarEntry>>();
        int j = 0;
        String airportName = "";


        bar_mMonths = new String[data1.size()];
        bar_name =new String[data1.size()];
        for (int i = 0; i < data1.size(); i++) {
            ArrayList<BarEntry> values = new ArrayList<>();
            values.add(new BarEntry((i + 1), data1.get(i).getCount()));
            stringArrayListMap.put("values" + i, values);
            System.out.println(i + ": " + data1.get(i).getCount());
          //  if (data1.get(i).getName() != null) {
                bar_mMonths[i] = ""+data1.get(i).getCode();
                bar_name[i]= ""+data1.get(i).getName();
           *//* } else {
                bar_mMonths[i] = "GSG";
            }*//*
            //if(i==(data1.size()-1){}
            /// airportName =data1.get(i).getLocationName()+",\n";
        }
        BarDataSet set1, set2, set3, set4, set5;
        // BarDataSet set1;
        List<BarDataSet> barsetlist = new ArrayList<>();
        ArrayList<IBarDataSet> dataSets = new ArrayList<>();
        if (bar_chart.getData() != null &&
                bar_chart.getData().getDataSetCount() > 0) {

            for (int i = 0; i < stringArrayListMap.size(); i++) {
                barsetlist.add(i, (BarDataSet) bar_chart.getData().getDataSetByIndex(i));
                barsetlist.get(i).setValues(stringArrayListMap.get("values" + i));
            }
            bar_chart.getData().notifyDataChanged();
            bar_chart.notifyDataSetChanged();
        } else {
            for (int i = 0; i < stringArrayListMap.size(); i++) {
                barsetlist.add(i, new BarDataSet(stringArrayListMap.get("values" + i), bar_mMonths[i]));

                barsetlist.get(i).setColor(Color.rgb(Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255)));
                dataSets.add(barsetlist.get(i));
            }
            // create 4 DataSets
            BarData data = new BarData(dataSets);
            data.setValueFormatter(new LargeValueFormatter());
            data.setValueTypeface(tfLight);

            bar_chart.setData(data);
            bar_chart.setFitBars(true);
        }
        bar_chart.invalidate();
    }*/
    private void setBuBarGraph1(List<CountResultDto> data1) {
        int [] color = new int[data1.size()];
        ArrayList<BarEntry> values = new ArrayList<>();
        bar_mMonths = new String[data1.size()];
        bar_name  = new String[data1.size()];
        for (int i = 0; i < data1.size(); i++) {
            values.add(new BarEntry((i),data1.get(i).getCount(),data1.get(i).getName()));
            bar_mMonths[i] = ""+data1.get(i).getCode();
            bar_name[i] = ""+data1.get(i).getName();
            color[i] = Color.rgb(Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255));
        }

        float start = 1f;


        /*for (int i = (int) start; i < start + count; i++) {
            float val = (float) (Math.random() * (range + 1));

            if (Math.random() * 100 < 25) {
                values.add(new BarEntry(i, val, getResources().getDrawable(R.drawable.star)));
            } else {
                values.add(new BarEntry(i, val));
            }
        }*/

        BarDataSet set1;

        if (bar_chart.getData() != null &&
                bar_chart.getData().getDataSetCount() > 0) {
            set1 = (BarDataSet) bar_chart.getData().getDataSetByIndex(0);
            set1.setValues(values);

            for (IDataSet set : bar_chart.getData().getDataSets()) {
                set.setDrawValues(false);
            }

            bar_chart.getData().notifyDataChanged();
            bar_chart.notifyDataSetChanged();





        } else {
            set1 = new BarDataSet(values, "The year 2017");

            set1.setDrawIcons(false);
           /* List<BarDataSet> barsetlist = new ArrayList<>();
            barsetlist.add(i, new BarDataSet(stringArrayListMap.get("values" + i), bar_mMonths[i]));

            barsetlist.get(i).setColor(Color.rgb(Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255), Utility.generateRandomNo(1, 255)));
            dataSets.add(barsetlist.get(i));*/


           /* int startColor1 = ContextCompat.getColor(getActivity(), android.R.color.holo_orange_light);
            int startColor2 = ContextCompat.getColor(getActivity(), android.R.color.holo_blue_light);
            int startColor3 = ContextCompat.getColor(getActivity(), android.R.color.holo_orange_light);
            int startColor4 = ContextCompat.getColor(getActivity(), android.R.color.holo_green_light);
            int startColor5 = ContextCompat.getColor(getActivity(), android.R.color.holo_red_light);

            int endColor1 = ContextCompat.getColor(getActivity(), android.R.color.holo_blue_dark);
            int endColor2 = ContextCompat.getColor(getActivity(), android.R.color.holo_purple);
            int endColor3 = ContextCompat.getColor(getActivity(), android.R.color.holo_green_dark);
            int endColor4 = ContextCompat.getColor(getActivity(), android.R.color.holo_red_dark);
            int endColor5 = ContextCompat.getColor(getActivity(), android.R.color.holo_orange_dark);

            List<Fill> gradientFills = new ArrayList<>();
            gradientFills.add(new Fill(startColor1, endColor1));
            gradientFills.add(new Fill(startColor2, endColor2));
            gradientFills.add(new Fill(startColor3, endColor3));
            gradientFills.add(new Fill(startColor4, endColor4));
            gradientFills.add(new Fill(startColor5, endColor5));

            set1.setFills(gradientFills);*/

            set1.setColors(color);
            ArrayList<IBarDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1);
            BarData data = new BarData(dataSets);
            data.setValueTextSize(9f);
            data.setValueTypeface(tfRegular);
            data.setBarWidth(0.9f);

            bar_chart.setData(data);

        }
        for (IDataSet set : bar_chart.getData().getDataSets()) {
            set.setDrawValues(false);
        }

        bar_chart.getData().notifyDataChanged();
        bar_chart.notifyDataSetChanged();
    }
    private void barchartUI1(View view) {
        bar_chart = view.findViewById(R.id.bar_chart1);
        bar_chart.setOnChartValueSelectedListener(this);

        bar_chart.setDrawBarShadow(false);
        bar_chart.setDrawValueAboveBar(true);

        bar_chart.getDescription().setEnabled(false);

        // if more than 60 entries are displayed in the chart, no values will be
        // drawn
        bar_chart.setMaxVisibleValueCount(60);

        // scaling can now only be done on x- and y-axis separately
        bar_chart.setPinchZoom(false);
        bar_chart.setScaleEnabled(false);

        bar_chart.setDrawGridBackground(false);



        //  bar_xAxis.setCenterAxisLabels(true);

        // chart.setDrawYLabels(false);

        // ValueFormatter xAxisFormatter = new DayAxisValueFormatter(bar_chart);
        // vertical grid lines
        //  bar_xAxis.enableGridDashedLine(10f, 5f, 1f);
        ValueFormatter valueFormatter = new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {

                return bar_mMonths[(int) value % bar_mMonths.length];
            }
        };

        XAxis xAxis = bar_chart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTypeface(tfRegular);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f); // only intervals of 1 day
        xAxis.setLabelCount(7);
        xAxis.setValueFormatter(valueFormatter);
        xAxis.setLabelRotationAngle(-20);

        // ValueFormatter custom = new MyValueFormatter("$");

        YAxis leftAxis = bar_chart.getAxisLeft();

        leftAxis.setLabelCount(8, false);
        //leftAxis.setValueFormatter(custom);
        leftAxis.setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
        leftAxis.setSpaceTop(15f);
        leftAxis.setAxisMinimum(0f); // this replaces setStartAtZero(true)
        leftAxis.setTypeface(tfRegular);

        leftAxis.setDrawAxisLine(true);
        leftAxis.setDrawGridLines(false);
        leftAxis.setGranularity(1.0f); // TO AVOID THE DECIMAL POINT
        leftAxis.setGranularityEnabled(true);

        bar_chart.setFitBars(true);

        YAxis rightAxis = bar_chart.getAxisRight();
        rightAxis.setDrawGridLines(false);
        // rightAxis.setTypeface(tfLight);
        rightAxis.setLabelCount(8, false);
        // rightAxis.setValueFormatter(custom);
        rightAxis.setSpaceTop(15f);
        rightAxis.setAxisMinimum(0f); // this replaces setStartAtZero(true)
        rightAxis.setEnabled(false);

        Legend l = bar_chart.getLegend();
        l.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        l.setHorizontalAlignment(Legend.LegendHorizontalAlignment.LEFT);
        l.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        l.setDrawInside(false);
        l.setForm(Legend.LegendForm.SQUARE);
        l.setFormSize(9f);
        l.setTextSize(11f);
        l.setXEntrySpace(4f);
        l.setEnabled(false);

        XYMarkerView mv = new XYMarkerView(getActivity(), valueFormatter,bugraphList);
        mv.setChartView(bar_chart); // For bounds control
        bar_chart.setMarker(mv); // Set the marker to the chart
        bar_chart.animateY(1500);
        // setting data
        /*seekBarY.setProgress(50);
        seekBarX.setProgress(12);*/

        // chart.setDrawLegend(false);
    }

    private void callApi(){
        if (Utility.isConnectingToInternet(context)) {
            progressBar.setVisibility(View.VISIBLE);
        }
        JSONObject json = new JSONObject();
/*

        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.TOTAL_REGISTRATION_COUNT, json, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.BU_COUNT, json, onFragmentCommunicator, getFragmentManager());
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.TEAM_COUNT, json, onFragmentCommunicator, getFragmentManager());

        RestApiJsonArrayCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.BU_WISE_GRAPH, "", null*/
/*jsonObject*//*
, onFragmentCommunicator, getFragmentManager());
        RestApiJsonArrayCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.OFFICE_LOCATION_WISE_GRAPH, "", null*/
/*jsonObject*//*
, onFragmentCommunicator, getFragmentManager());
*/


    }
    private void initView(View view) {

        txt_total_reg_count = (TextView) view.findViewById(R.id.txt_total_reg_count);
        txt_bu_count = (TextView) view.findViewById(R.id.txt_bu_count);
        txt_team_count = (TextView) view.findViewById(R.id.txt_team_count);
        swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipeRefreshLayout);
        progressBar=(ProgressBar)view.findViewById(R.id.progressBar);

        callApi();
       /* tvX = view.findViewById(R.id.tvXMax);
        tvY = view.findViewById(R.id.tvYMax);


        seekBarX = view.findViewById(R.id.seekBar1);
        seekBarX.setOnSeekBarChangeListener(this);
        seekBarY = view.findViewById(R.id.seekBar2);
        seekBarY.setMax(180);
        seekBarY.setOnSeekBarChangeListener(this);*/
        Utility.showOverlay(getChildFragmentManager());


        {   // // Chart Style // //
            chart = view.findViewById(R.id.chart1);

            // background color
            chart.setBackgroundColor(Color.WHITE);

            // disable description text
            chart.getDescription().setEnabled(false);

            // enable touch gestures
            chart.setTouchEnabled(true);

            // set listeners
            chart.setOnChartValueSelectedListener(this);
            chart.setDrawGridBackground(false);
            // create marker to display box when values are selected
            //  MyMarkerView mv = new MyMarkerView(getActivity(), R.layout.custom_marker_view);


            // Set the marker to the chart
            // mv.setChartView(chart);
            // chart.setMarker(mv);
            // enable scaling and dragging
            chart.setDragEnabled(true);

            chart.setScaleEnabled(false);
            // chart.setScaleXEnabled(true);
            // chart.setScaleYEnabled(true);

            // force pinch zoom along both axis
            // chart.setPinchZoom(true);
        }


        {   // // X-Axis Style // //
            xAxis = chart.getXAxis();
            ///sachin
            xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
            xAxis.setAxisMinimum(0f);
            xAxis.setGranularity(1f);
            ///
            // vertical grid lines
            xAxis.enableGridDashedLine(10f, 5f, 1f);
            ValueFormatter valueFormatter = new ValueFormatter() {
                @Override
                public String getFormattedValue(float value) {
                    // return String.valueOf((int) value);
                    return mMonths[(int) value % mMonths.length];
                }
            };
            xAxis.setLabelRotationAngle(-30);
            xAxis.setValueFormatter(valueFormatter);
            xAxis.setDrawGridLines(false);
            xAxis.setDrawAxisLine(true);

            XYMarkerView xym = new XYMarkerView(getActivity(), valueFormatter,officeLocationgraphList);
            // Set the marker to the chart
            xym.setChartView(chart);
            chart.setMarker(xym);

        }

        {   // // Y-Axis Style // //
            yAxis = chart.getAxisLeft();


            // disable dual axis (only use LEFT axis)
            chart.getAxisRight().setEnabled(false);
            chart.getLegend().setEnabled(false);


            // horizontal grid lines
            yAxis.enableGridDashedLine(4f, 10f, 0f);

            // axis range
            yAxis.setAxisMaximum(200f);
            yAxis.setAxisMinimum(0f);
        }

        {   // // Create Limit Lines // //
            /*LimitLine llXAxis = new LimitLine(9f, "Index 10");
            llXAxis.setLineWidth(4f);
            llXAxis.enableDashedLine(10f, 10f, 0f);
            llXAxis.setLabelPosition(LimitLine.LimitLabelPosition.RIGHT_BOTTOM);
            llXAxis.setTextSize(10f);
            llXAxis.setTypeface(tfRegular);

            LimitLine ll1 = new LimitLine(100f, "Upper Limit");
            ll1.setLineWidth(4f);
            ll1.enableDashedLine(10f, 10f, 0f);
            ll1.setLabelPosition(LimitLine.LimitLabelPosition.RIGHT_TOP);
            ll1.setTextSize(10f);
            ll1.setTypeface(tfRegular);

            LimitLine ll2 = new LimitLine(50f, "Lower Limit");
            ll2.setLineWidth(4f);
            ll2.enableDashedLine(10f, 10f, 0f);
            ll2.setLabelPosition(LimitLine.LimitLabelPosition.RIGHT_BOTTOM);
            ll2.setTextSize(10f);
            ll2.setTypeface(tfRegular);

            // draw limit lines behind data instead of on top
            yAxis.setDrawLimitLinesBehindData(true);
            xAxis.setDrawLimitLinesBehindData(true);

            // add limit lines
            yAxis.addLimitLine(ll1);
            yAxis.addLimitLine(ll2);
            xAxis.addLimitLine(llXAxis);*/
        }

        // add data
       /* seekBarX.setProgress(45);
        seekBarY.setProgress(180);*/
        //   setData(45, 180);

        // draw points over time
        chart.animateX(1500);

        // get the legend (only possible after setting data)
        Legend l = chart.getLegend();
        // draw legend entries as lines
        l.setForm(Legend.LegendForm.LINE);

        //Remove value from point
        barchartUI1(view);

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Refresh itemsoo
                refreshItems();
            }

        });

    }

    private void refreshItems() {
        swipeRefreshLayout.setRefreshing(true);
        swipeRefreshLayout.setEnabled(false);
        progressBar.setVisibility(View.VISIBLE);
        callApi();
    }
    void onItemsLoadComplete() {
        try {
            swipeRefreshLayout.setEnabled(true);
            swipeRefreshLayout.setRefreshing(false);
        } catch (Exception e) {

        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {


       /* JSONObject jsonObject = new JSONObject();
        RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, getActivity(), ApiRequestReferralCode.getDataOfInfectedPeoplePerDay, jsonObject, onFragmentCommunicator, getFragmentManager());
*/

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onValueSelected(Entry e, Highlight h) {
        Log.i("Entry selected", e.toString());
        Log.i("LOW HIGH", "low: " + chart.getLowestVisibleX() + ", high: " + chart.getHighestVisibleX());
        Log.i("MIN MAX", "xMin: " + chart.getXChartMin() + ", xMax: " + chart.getXChartMax() + ", yMin: " + chart.getYChartMin() + ", yMax: " + chart.getYChartMax());

    }

    @Override
    public void onNothingSelected() {

    }

    private void setLineOfficeData(int count, float range, List<CountResultDto> peoplePerdayResultDtos) {

        ArrayList<Entry> values = new ArrayList<>();

        /*for (int i = 0; i < count; i++) {

            float val = (float) (Math.random() * range) - 30;
            values.add(new Entry(i, val, getResources().getDrawable(R.drawable.arrow)));
        }*/

        /* mMonths = new String[distinct.size()];
        int j=0;
        for (String s: distinct) {
            System.out.println(j + ": " + Collections.frequency(list, s));
            values.add(new BarEntry(j, Collections.frequency(list, s),s));
            mMonths[j]=s;
            j++;
        }*/
        mMonths = new String[peoplePerdayResultDtos.size()];
        line_name = new String[peoplePerdayResultDtos.size()];
        float topcount = 0;
        for (int i = 0; i < peoplePerdayResultDtos.size(); i++) {

            values.add(new BarEntry(i, peoplePerdayResultDtos.get(i).getCount(),peoplePerdayResultDtos.get(i).getName()));
            String date1 = peoplePerdayResultDtos.get(i).getCode();
            //if (date1 != null) {
            mMonths[i] = ""+date1;
            line_name[i] = ""+peoplePerdayResultDtos.get(i).getName();//date1.substring(0, date1.length() - 5);
            /*} else {
                mMonths[i] = "GSG";
            }*/

            topcount = peoplePerdayResultDtos.get(i).getCount() > topcount ? peoplePerdayResultDtos.get(i).getCount() : topcount;

        }

        yAxis.setAxisMaximum(topcount + 5f);
        yAxis.setAxisMinimum(0f);
        LineDataSet set1;


        if (chart.getData() != null &&
                chart.getData().getDataSetCount() > 0) {
            set1 = (LineDataSet) chart.getData().getDataSetByIndex(0);
            set1.setValues(values);
            set1.notifyDataSetChanged();
            chart.getData().notifyDataChanged();
            chart.notifyDataSetChanged();
        } else {
            // create a dataset and give it a type
            set1 = new LineDataSet(values, "");

            set1.setDrawIcons(false);

            // draw dashed line
            set1.enableDashedLine(10f, 0f, 0f);

            // black lines and points
            set1.setColor(Color.RED);
            set1.setCircleColor(Color.BLUE);

            // line thickness and point size
            set1.setLineWidth(3f);
            set1.setCircleRadius(3f);

            // draw points as solid circles
            set1.setDrawCircleHole(true);

            // customize legend entry
            set1.setFormLineWidth(1f);
            set1.setFormLineDashEffect(new DashPathEffect(new float[]{10f, 5f}, 0f));
            set1.setFormSize(12.f);

            // text size of values
            set1.setValueTextSize(9f);

            // draw selection line as dashed
            set1.enableDashedHighlightLine(10f, 5f, 0f);

            // set the filled area
            set1.setDrawFilled(false);
            set1.setFillFormatter(new IFillFormatter() {
                @Override
                public float getFillLinePosition(ILineDataSet dataSet, LineDataProvider dataProvider) {
                    return chart.getAxisLeft().getAxisMinimum();
                }
            });

            // set color of filled area
            if (Utils.getSDKInt() >= 18) {
                // drawables only supported on api level 18 and above
                Drawable drawable = ContextCompat.getDrawable(getActivity(), R.drawable.btn_bg_blue);
                set1.setFillDrawable(drawable);
            } else {
                set1.setFillColor(Color.BLACK);
            }

            ArrayList<ILineDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1); // add the data sets

            // create a data object with the data sets
            LineData data = new LineData(dataSets);

            // set data
            chart.setData(data);
        }


        List<ILineDataSet> sets = chart.getData()
                .getDataSets();

        for (ILineDataSet iSet : sets) {

            LineDataSet set = (LineDataSet) iSet;
            set.setMode(LineDataSet.Mode.CUBIC_BEZIER);
            //set.setDrawValues(!set.isDrawValuesEnabled());
            set.setDrawValues(false);
            /*set.setMode(set.getMode() == LineDataSet.Mode.CUBIC_BEZIER
                    ? LineDataSet.Mode.LINEAR
                    :  LineDataSet.Mode.CUBIC_BEZIER);*/
        }


        chart.invalidate();

    }

    ArrayList<CountResultDto> officeLocationgraphList, bugraphList;
    OnFragmentCommunicator onFragmentCommunicator = new OnFragmentCommunicator() {

        @Override
        public void OnCommunicator(ApiRequestReferralCode api, String response_info, JSONArray jsonArray, JSONObject jobject) {

            switch (api) {
                case TOTAL_REGISTRATION_COUNT:
                    Utility.hideOverlay(getFragmentManager());
                    try {
                        List<CountResultDto> data = new ArrayList<CountResultDto>();
                        if (jobject.has("count")) {
                            if (Integer.parseInt(jobject.getString("count")) > 0) {
                                Gson gson = new Gson();
                                CountResultDto countResultDto = gson.fromJson(String.valueOf(/*sData*/jobject), CountResultDto.class);
                                //  data = countResultDto.getSearchResults();
                                txt_total_reg_count.setText("" + countResultDto.getCount());
                                txt_total_reg_count.startAnimation(bouce);
                            } else {

                            }
                        }
                    } catch (Exception e) {

                    }
                    break;

                case BU_COUNT:
                    Utility.hideOverlay(getFragmentManager());
                    try {
                        List<CountResultDto> data = new ArrayList<CountResultDto>();
                        if (jobject.has("count")) {
                            if (Integer.parseInt(jobject.getString("count")) > 0) {
                                Gson gson = new Gson();
                                CountResultDto countResultDto = gson.fromJson(String.valueOf(/*sData*/jobject), CountResultDto.class);
                                //  data = countResultDto.getSearchResults();
                                txt_bu_count.setText("" + countResultDto.getCount());
                                txt_bu_count.startAnimation(bouce);
                            } else {

                            }
                        }
                    } catch (Exception e) {

                    }
                    break;

                case TEAM_COUNT:
                    Utility.hideOverlay(getFragmentManager());
                    try {
                        List<CountResultDto> data = new ArrayList<CountResultDto>();
                        if (jobject.has("count")) {
                            if (Integer.parseInt(jobject.getString("count")) > 0) {
                                Gson gson = new Gson();
                                CountResultDto countResultDto = gson.fromJson(String.valueOf(/*sData*/jobject), CountResultDto.class);
                                //  data = countResultDto.getSearchResults();
                                txt_team_count.setText("" + countResultDto.getCount());
                                txt_team_count.startAnimation(bouce);
                            } else {

                            }
                        }
                    } catch (Exception e) {

                    }
                    break;
                case BU_WISE_GRAPH:
                    try {
                        progressBar.setVisibility(View.GONE);
                        onItemsLoadComplete();
                        Gson gson = new Gson();
                        bugraphList = new ArrayList<CountResultDto>();

                        Type userListType = new TypeToken<ArrayList<CountResultDto>>() {
                        }.getType();
                        bugraphList = gson.fromJson(jsonArray.toString(), userListType);
                        String str= "[\n" +
                                "    {\n" +
                                "        \"name\": \"GSG\",\n" +
                                "        \"count\": 13,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"2\",\n" +
                                "        \"count\": 7,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "        \n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Cash Management\",\n" +
                                "        \"count\": 2,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Government Solution Group\",\n" +
                                "        \"count\": 15,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Banking Services\",\n" +
                                "        \"count\": 5,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    }\n" +
                                "]";

                       /* bugraphList = new ArrayList<CountResultDto>();

                        Type userListType1 = new TypeToken<ArrayList<CountResultDto>>() {
                        }.getType();
                        bugraphList = gson.fromJson(str, userListType1);*/
                        setBuBarGraph1(bugraphList);
                    } catch (NumberFormatException e) {

                    } catch (JsonIOException e) {
                        Utility.hideOverlay(getFragmentManager());
                    }

                    break;

                /*case OFFICE_LOCATION_WISE_GRAPH:
                    Utility.hideOverlay(getFragmentManager());
                    try {
                        officeLocationgraphList= new ArrayList<CountResultDto>();
                        if (jobject.has("count")) {
                            if (Integer.parseInt(jobject.getString("count")) > 0) {
                                Gson gson = new Gson();
                                CountResultDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(*//*sData*//*jobject), CountResultDto.class);
                               // data = dataOfInfectedPeopleperdayDto.getSearchResults();
                                //seekBarX.setProgress(Utility.generateRandomNo(30,200));
                               // setData(seekBarX.getProgress(), seekBarY.getProgress(), data);
                                setLineOfficeData(0,0,officeLocationgraphList);
                            }
                            else{
                                //   seekBarX.setProgress(Utility.generateRandomNo(30,200));
                               // setData(seekBarX.getProgress(), seekBarY.getProgress(), data);
                                setLineOfficeData(0,0,officeLocationgraphList);
                            }
                        }
                    }
                    catch (Exception e){

                    }

                    break;*/
                case OFFICE_LOCATION_WISE_GRAPH:
                    try {
                        onItemsLoadComplete();
                        Gson gson = new Gson();
                        officeLocationgraphList = new ArrayList<CountResultDto>();

                        Type userListType = new TypeToken<ArrayList<CountResultDto>>() {
                        }.getType();
                        officeLocationgraphList = gson.fromJson(jsonArray.toString(), userListType);

                        String ss ="[\n" +
                                "    {\n" +
                                "        \"name\": \"GSG\",\n" +
                                "        \"count\": 13,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"2\",\n" +
                                "        \"count\": 7,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "        \n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Cash Management\",\n" +
                                "        \"count\": 2,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Government Solution Group\",\n" +
                                "        \"count\": 15,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    },\n" +
                                "    {\n" +
                                "        \"name\": \"Banking Services\",\n" +
                                "        \"count\": 5,\n" +
                                "        \"code\":\"GSG\"\n" +
                                "    }\n" +
                                "]";

                       /* officeLocationgraphList = new ArrayList<CountResultDto>();

                        Type userListType1 = new TypeToken<ArrayList<CountResultDto>>() {
                        }.getType();
                        officeLocationgraphList = gson.fromJson(ss.toString(), userListType1);*/
                        setLineOfficeData(0, 0, officeLocationgraphList);




                        // seekBarX.setProgress(Utility.generateRandomNo(30,200));

                    } catch (NumberFormatException e) {

                    } catch (JsonIOException e) {
                        Utility.hideOverlay(getFragmentManager());
                    }

                    break;
                /*case GET_PARAMETER_WISE_PATIENT_REPORT:
                    Utility.hideOverlay(getFragmentManager());
                    try {
                        List<DataOfinfectedPeoplePerdayResultDto> data = new ArrayList<DataOfinfectedPeoplePerdayResultDto>();
                        if (jobject.has("count")) {
                            if (Integer.parseInt(jobject.getString("count")) > 0) {
                                Gson gson = new Gson();
                                DataOfInfectedPeoplePerDayDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(*//*sData*//*jobject), DataOfInfectedPeoplePerDayDto.class);
                                data = dataOfInfectedPeopleperdayDto.getSearchResults();

                            } else {

                            }
                        }
                    } catch (Exception e) {

                    }

                    break;*/
              /*  case getDataOfInfectedPeoplePerDay:

                    Utility.hideOverlay(getFragmentManager());
                    try {
                        if (jobject.has("count")) {
                            Gson gson = new Gson();
                            DataOfInfectedPeoplePerDayDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(*//*sData*//*jobject), DataOfInfectedPeoplePerDayDto.class);
                            List<DataOfinfectedPeoplePerdayResultDto> data = dataOfInfectedPeopleperdayDto.getSearchResults();
                            // seekBarX.setProgress(Utility.generateRandomNo(30, 200));
                            //  setLineOfficeData(0,0, data);
                        } else {

                        }
                    } catch (NumberFormatException e) {

                    } catch (JsonIOException e) {
                        Utility.hideOverlay(getFragmentManager());
                    } *//*catch (JSONException e) {
                        e.printStackTrace();
                    }*//*
                    break;*/
            }
        }

        @Override
        public void OnComminicateErrorListner(ApiRequestReferralCode api, JSONObject jsonObject, String error) {
            try {
                if (jsonObject.has("status")) {
                    if (jsonObject.has("message")) {
                        Utility.showToastOverlay(getActivity().getSupportFragmentManager(), jsonObject.getString("message"), R.mipmap.error_icon);
                    }
                } else {
                    Utility.showToastOverlay(getActivity().getSupportFragmentManager(), error, R.mipmap.error_icon);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    };

    public interface OnFragmentInteractionListener {
        // TODO: Update argument type and name
        void onFragmentInteraction(Uri uri);
    }

   /* @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {

        super.onCreateOptionsMenu(menu, inflater);
        menu.clear();
        inflater.inflate(R.menu.line, menu);
    }*/

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            /*  case R.id.viewGithub: {
             *//* Intent i = new Intent(Intent.ACTION_VIEW);
                i.setLineOfficeData(Uri.parse("https://github.com/PhilJay/MPAndroidChart/blob/master/MPChartExample/src/com/xxmassdeveloper/mpchartexample/LineChartActivity1.java"));
                startActivity(i);*//*
                break;
            }*/
            case R.id.actionToggleValues: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    set.setDrawValues(!set.isDrawValuesEnabled());
                }

                chart.invalidate();
                break;
            }
            case R.id.actionToggleIcons: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    set.setDrawIcons(!set.isDrawIconsEnabled());
                }

                chart.invalidate();
                break;
            }
            case R.id.actionToggleHighlight: {
                if (chart.getData() != null) {
                    chart.getData().setHighlightEnabled(!chart.getData().isHighlightEnabled());
                    chart.invalidate();
                }
                break;
            }
            case R.id.actionToggleFilled: {

                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    if (set.isDrawFilledEnabled())
                        set.setDrawFilled(false);
                    else
                        set.setDrawFilled(true);
                }
                chart.invalidate();
                break;
            }
            case R.id.actionToggleCircles: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    if (set.isDrawCirclesEnabled())
                        set.setDrawCircles(false);
                    else
                        set.setDrawCircles(true);
                }
                chart.invalidate();
                break;
            }
            case R.id.actionToggleCubic: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    set.setMode(set.getMode() == LineDataSet.Mode.CUBIC_BEZIER
                            ? LineDataSet.Mode.LINEAR
                            : LineDataSet.Mode.CUBIC_BEZIER);
                }
                chart.invalidate();


                break;
            }
            case R.id.actionToggleStepped: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    set.setMode(set.getMode() == LineDataSet.Mode.STEPPED
                            ? LineDataSet.Mode.LINEAR
                            : LineDataSet.Mode.STEPPED);
                }
                chart.invalidate();
                break;
            }
            case R.id.actionToggleHorizontalCubic: {
                List<ILineDataSet> sets = chart.getData()
                        .getDataSets();

                for (ILineDataSet iSet : sets) {

                    LineDataSet set = (LineDataSet) iSet;
                    set.setMode(set.getMode() == LineDataSet.Mode.HORIZONTAL_BEZIER
                            ? LineDataSet.Mode.LINEAR
                            : LineDataSet.Mode.HORIZONTAL_BEZIER);
                }
                chart.invalidate();
                break;
            }
            case R.id.actionTogglePinch: {
                if (chart.isPinchZoomEnabled())
                    chart.setPinchZoom(false);
                else
                    chart.setPinchZoom(true);

                chart.invalidate();
                break;
            }
            case R.id.actionToggleAutoScaleMinMax: {
                chart.setAutoScaleMinMaxEnabled(!chart.isAutoScaleMinMaxEnabled());
                chart.notifyDataSetChanged();
                break;
            }
            case R.id.animateX: {
                chart.animateX(2000);
                break;
            }
            case R.id.animateY: {
                chart.animateY(2000, Easing.EaseInCubic);
                break;
            }
            case R.id.animateXY: {
                chart.animateXY(2000, 2000);
                break;
            }
          /*  case R.id.actionSave: {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    saveToGallery();
                } else {
                    requestStoragePermission(chart);
                }
                break;
            }*/
        }
        return super.onOptionsItemSelected(item);
    }

    // TODO: Rename method, update argument and hook method into UI event
    public void onButtonPressed(Uri uri) {
        if (mListener != null) {
            mListener.onFragmentInteraction(uri);
        }
    }
}

