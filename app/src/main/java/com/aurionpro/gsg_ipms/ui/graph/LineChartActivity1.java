
package com.aurionpro.gsg_ipms.ui.graph;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.interfaces.OnFragmentCommunicator;
import com.aurionpro.gsg_ipms.model.dashboard.DataOfInfectedPeoplePerDayDto;
import com.aurionpro.gsg_ipms.model.dashboard.DataOfinfectedPeoplePerdayResultDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailsResultDto;
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode;
import com.aurionpro.gsg_ipms.network.RestApiJsonCall;
import com.aurionpro.gsg_ipms.network.RestApiStringCall;
import com.aurionpro.gsg_ipms.ui.graph.custom.MyMarkerView;
import com.aurionpro.gsg_ipms.utility.Utility;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.Legend.LegendForm;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.LimitLine.LimitLabelPosition;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.Utils;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Example of a heavily customized {@link LineChart} with limit lines, custom line shapes, etc.
 *
 * @since 1.7.4
 * @version 3.1.0
 */
public class LineChartActivity1 extends DemoBase implements OnSeekBarChangeListener,
        OnChartValueSelectedListener, RestApiJsonCall.VolleyCallback, RestApiStringCall.VolleyCallback {
    private String[] mMonths = null;
    private LineChart chart;
    private SeekBar seekBarX, seekBarY;
    private TextView tvX, tvY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      /*  getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
        setContentView(R.layout.activity_linechart);
gson_data();

        setTitle("LineChartActivity1");

        tvX = findViewById(R.id.tvXMax);
        tvY = findViewById(R.id.tvYMax);

        seekBarX = findViewById(R.id.seekBar1);
        seekBarX.setOnSeekBarChangeListener(this);

        seekBarY = findViewById(R.id.seekBar2);
        seekBarY.setMax(180);
        seekBarY.setOnSeekBarChangeListener(this);


        {   // // Chart Style // //
            chart = findViewById(R.id.chart1);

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
            MyMarkerView mv = new MyMarkerView(this, R.layout.custom_marker_view);

            // Set the marker to the chart
            mv.setChartView(chart);
            chart.setMarker(mv);

            // enable scaling and dragging
            chart.setDragEnabled(true);
            chart.setScaleEnabled(true);
            // chart.setScaleXEnabled(true);
            // chart.setScaleYEnabled(true);

            // force pinch zoom along both axis
            chart.setPinchZoom(false);
        }

        XAxis xAxis;
        {   // // X-Axis Style // //
            xAxis = chart.getXAxis();
            ///sachin
            xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
            xAxis.setAxisMinimum(0f);
            xAxis.setGranularity(1f);
            ///
            // vertical grid lines
            xAxis.enableGridDashedLine(10f, 10f, 1f);
            xAxis.setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value) {
                   // return String.valueOf((int) value);
                    return mMonths[(int) value % mMonths.length];
                }
            });
        }

        YAxis yAxis;
        {   // // Y-Axis Style // //
            yAxis = chart.getAxisLeft();


            // disable dual axis (only use LEFT axis)
            chart.getAxisRight().setEnabled(false);

            // horizontal grid lines
            yAxis.enableGridDashedLine(4f, 10f, 0f);

            // axis range
            yAxis.setAxisMaximum(150f);
            yAxis.setAxisMinimum(0f);
        }


        {   // // Create Limit Lines // //
           /* LimitLine llXAxis = new LimitLine(9f, "Index 10");
            llXAxis.setLineWidth(4f);
            llXAxis.enableDashedLine(10f, 10f, 0f);
            llXAxis.setLabelPosition(LimitLabelPosition.RIGHT_BOTTOM);
            llXAxis.setTextSize(10f);
            llXAxis.setTypeface(tfRegular);*/

            LimitLine ll1 = new LimitLine(100f, "Upper Limit");
            ll1.setLineWidth(4f);
            ll1.enableDashedLine(10f, 10f, 0f);
            ll1.setLabelPosition(LimitLabelPosition.RIGHT_TOP);
            ll1.setTextSize(10f);
            ll1.setTypeface(tfRegular);

            LimitLine ll2 = new LimitLine(50f, "Lower Limit");
            ll2.setLineWidth(4f);
            ll2.enableDashedLine(10f, 10f, 0f);
            ll2.setLabelPosition(LimitLabelPosition.RIGHT_BOTTOM);
            ll2.setTextSize(10f);
            ll2.setTypeface(tfRegular);

            // draw limit lines behind data instead of on top
            yAxis.setDrawLimitLinesBehindData(true);
            xAxis.setDrawLimitLinesBehindData(true);

            // add limit lines
            yAxis.addLimitLine(ll1);
            yAxis.addLimitLine(ll2);
            //xAxis.addLimitLine(llXAxis);
        }

        // add data
        seekBarX.setProgress(45);
        seekBarY.setProgress(180);
     //   setData(45, 180);

        // draw points over time
        chart.animateX(1500);

        // get the legend (only possible after setting data)
        Legend l = chart.getLegend();

        // draw legend entries as lines
        l.setForm(LegendForm.LINE);
    }

    private void setData(int count, float range,List<DataOfinfectedPeoplePerdayResultDto> peoplePerdayResultDtos) {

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
        for(int i =0;i<peoplePerdayResultDtos.size();i++){


            values.add(new BarEntry(i, peoplePerdayResultDtos.get(i).getCount()));
            mMonths[i]=peoplePerdayResultDtos.get(i).getDateWise();
        }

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
            set1 = new LineDataSet(values, "Traveller Count Day wise");

            set1.setDrawIcons(false);

            // draw dashed line
            set1.enableDashedLine(10f, 5f, 0f);

            // black lines and points
            set1.setColor(Color.BLACK);
            set1.setCircleColor(Color.BLACK);

            // line thickness and point size
            set1.setLineWidth(1f);
            set1.setCircleRadius(3f);

            // draw points as solid circles
            set1.setDrawCircleHole(false);

            // customize legend entry
            set1.setFormLineWidth(1f);
            set1.setFormLineDashEffect(new DashPathEffect(new float[]{10f, 5f}, 0f));
            set1.setFormSize(15.f);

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
                Drawable drawable = ContextCompat.getDrawable(this, R.drawable.btn_bg_blue);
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
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.line, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {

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
                if(chart.getData() != null) {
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
                            :  LineDataSet.Mode.CUBIC_BEZIER);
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
                            :  LineDataSet.Mode.STEPPED);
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
                            :  LineDataSet.Mode.HORIZONTAL_BEZIER);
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
            case R.id.actionSave: {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    saveToGallery();
                } else {
                    requestStoragePermission(chart);
                }
                break;
            }
        }
        return true;
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

        tvX.setText(String.valueOf(seekBarX.getProgress()));
        tvY.setText(String.valueOf(seekBarY.getProgress()));
        JSONObject jsonObject = new JSONObject();
       // RestApiJsonCall.Companion.getInstance().postServerJsonResponse(Request.Method.GET, LineChartActivity1.this, ApiRequestReferralCode.getDataOfInfectedPeoplePerDay, jsonObject,null /*onFragmentCommunicator*/, null/*getFragmentManager()*/);

        // redraw
        chart.invalidate();
    }

    @Override
    protected void saveToGallery() {
        saveToGallery(chart, "LineChartActivity1");
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {}

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {}

    @Override
    public void onValueSelected(Entry e, Highlight h) {
        Log.i("Entry selected", e.toString());
        Log.i("LOW HIGH", "low: " + chart.getLowestVisibleX() + ", high: " + chart.getHighestVisibleX());
        Log.i("MIN MAX", "xMin: " + chart.getXChartMin() + ", xMax: " + chart.getXChartMax() + ", yMin: " + chart.getYChartMin() + ", yMax: " + chart.getYChartMax());
    }

    @Override
    public void onNothingSelected() {
        Log.i("Nothing selected", "Nothing selected.");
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
                "            \"travellingDestination\": \"India\",\n" +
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
                "            \"travellingDestination\": \"BOM\",\n" +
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
            list.add(travellerDetailsResultDtos.get(i).getTravellerCountryOfOrgin());
        }

        // List<String> list = Arrays.asList("B", "A", "A", "C", "B", "A");

        distinct = new HashSet<String>(list);
        for (String s: distinct) {
            System.out.println(s + ": " + Collections.frequency(list, s));
        }



    }
    Set<String> distinct;
    List<String> list;

    @Override
    public void onSuccessResponse(ApiRequestReferralCode api, String response_info, JSONArray jsonArray, JSONObject jobject, OnFragmentCommunicator fragmentCommunicator) {
        //fragmentCommunicator.OnCommunicator(api, response_info, jsonArray, jobject);


       String sData = "{\n" +
               "\"searchResults\": [\n" +
               "  {\n" +
               "\"dateWise\": \"23 Mar 2020\",\n" +
               "\"count\": 25\n" +
               "},\n" +
               "  {\n" +
               "\"dateWise\": \"25 Mar 2020\",\n" +
               "\"count\":10\n" +
               "},\n" +
               "  {\n" +
               "\"dateWise\": \"26 Mar 2020\",\n" +
               "\"count\": 50\n" +
               "}\n" +
               "],\n" +
               "\"count\": 3\n" +
               "}  ";
        Gson gson = new Gson();
        DataOfInfectedPeoplePerDayDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(sData/*jobject*/), DataOfInfectedPeoplePerDayDto.class);
       List<DataOfinfectedPeoplePerdayResultDto> data = dataOfInfectedPeopleperdayDto.getSearchResults();

        setData(seekBarX.getProgress(), seekBarY.getProgress(),data);

    }

    @Override
    public void onErrorResponse(ApiRequestReferralCode api, String error, OnFragmentCommunicator fragmentCommunicator) {
        Utility.showToastOverlay(getSupportFragmentManager(),error,R.mipmap.error_icon);
        //fragmentCommunicator.OnComminicateErrorListner(api, error);
    }
}
