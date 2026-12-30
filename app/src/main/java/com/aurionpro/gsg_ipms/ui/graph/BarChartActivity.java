package com.aurionpro.gsg_ipms.ui.graph;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.model.dashboard.DataOfInfectedPeopleAirportDto;
import com.aurionpro.gsg_ipms.model.dashboard.DataOfInfectedPeopleAirportResultDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailsResultDto;
import com.aurionpro.gsg_ipms.ui.graph.custom.DayAxisValueFormatter;
import com.aurionpro.gsg_ipms.ui.graph.custom.MyValueFormatter;
import com.aurionpro.gsg_ipms.ui.graph.custom.XYMarkerView;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.Legend.LegendForm;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.XAxis.XAxisPosition;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.components.YAxis.AxisDependency;
import com.github.mikephil.charting.components.YAxis.YAxisLabelPosition;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.github.mikephil.charting.utils.MPPointF;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BarChartActivity extends DemoBase implements OnSeekBarChangeListener,
        OnChartValueSelectedListener {

    private BarChart chart;
    private SeekBar seekBarX, seekBarY;
    private TextView tvX, tvY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_barchart);
gson_data();
        setTitle("BarChartActivity");

        tvX = findViewById(R.id.tvXMax);
        tvY = findViewById(R.id.tvYMax);

        seekBarX = findViewById(R.id.seekBar1);
        seekBarY = findViewById(R.id.seekBar2);

        seekBarY.setOnSeekBarChangeListener(this);
        seekBarX.setOnSeekBarChangeListener(this);

        chart = findViewById(R.id.chart1);
        chart.setOnChartValueSelectedListener(this);

        chart.setDrawBarShadow(false);
        chart.setDrawValueAboveBar(true);

        chart.getDescription().setEnabled(false);

        // if more than 60 entries are displayed in the chart, no values will be
        // drawn
        chart.setMaxVisibleValueCount(60);

        // scaling can now only be done on x- and y-axis separately
        chart.setPinchZoom(false);

        chart.setDrawGridBackground(false);
        // chart.setDrawYLabels(false);

        ValueFormatter xAxisFormatter = new DayAxisValueFormatter(chart);

        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxisPosition.BOTTOM);
        xAxis.setTypeface(tfLight);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f); // only intervals of 1 day
        xAxis.setLabelCount(7);
        xAxis.setValueFormatter(xAxisFormatter);

        ValueFormatter custom = new MyValueFormatter("$");

        YAxis leftAxis = chart.getAxisLeft();
        leftAxis.setTypeface(tfLight);
        leftAxis.setLabelCount(8, false);
        leftAxis.setValueFormatter(custom);
        leftAxis.setPosition(YAxisLabelPosition.OUTSIDE_CHART);
        leftAxis.setSpaceTop(15f);
        leftAxis.setAxisMinimum(0f); // this replaces setStartAtZero(true)

        YAxis rightAxis = chart.getAxisRight();
        rightAxis.setDrawGridLines(false);
        rightAxis.setTypeface(tfLight);
        rightAxis.setLabelCount(8, false);
        rightAxis.setValueFormatter(custom);
        rightAxis.setSpaceTop(15f);
        rightAxis.setAxisMinimum(0f); // this replaces setStartAtZero(true)

        Legend l = chart.getLegend();
        l.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        l.setHorizontalAlignment(Legend.LegendHorizontalAlignment.LEFT);
        l.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        l.setDrawInside(false);
        l.setForm(LegendForm.SQUARE);
        l.setFormSize(9f);
        l.setTextSize(11f);
        l.setXEntrySpace(4f);

        XYMarkerView mv = new XYMarkerView(this, xAxisFormatter);
        mv.setChartView(chart); // For bounds control
        chart.setMarker(mv); // Set the marker to the chart

        // setting data
        seekBarY.setProgress(50);
        seekBarX.setProgress(12);

        // chart.setDrawLegend(false);
    }

    private void setData(int count, float range,List<DataOfInfectedPeopleAirportResultDto> data1) {

        float start = 0;

        ArrayList<BarEntry> values = new ArrayList<>();
        for (int i = (int) start; i < data1.size(); i++){
            values.add(new BarEntry(i, data1.get(i).getCount()));
        }

     /*   for (int i = (int) start; i < start + count; i++) {
            float val = (float) (Math.random() * (range + 1));

            if (Math.random() * 100 < 25) {
                values.add(new BarEntry(i, val, getResources().getDrawable(R.drawable.arrow)));
            } else {
                values.add(new BarEntry(i, val));
            }
        }*/

        BarDataSet set1;

        if (chart.getData() != null &&
                chart.getData().getDataSetCount() > 0) {
            set1 = (BarDataSet) chart.getData().getDataSetByIndex(0);
            set1.setValues(values);
            chart.getData().notifyDataChanged();
            chart.notifyDataSetChanged();

        } else {
            set1 = new BarDataSet(values, "The year 2017");

            set1.setDrawIcons(false);

            int startColor1 = ContextCompat.getColor(this, android.R.color.holo_orange_light);
            int startColor2 = ContextCompat.getColor(this, android.R.color.holo_blue_light);
            int startColor3 = ContextCompat.getColor(this, android.R.color.holo_orange_light);
            int startColor4 = ContextCompat.getColor(this, android.R.color.holo_green_light);
            int startColor5 = ContextCompat.getColor(this, android.R.color.holo_red_light);
            int endColor1 = ContextCompat.getColor(this, android.R.color.holo_blue_dark);
            int endColor2 = ContextCompat.getColor(this, android.R.color.holo_purple);
            int endColor3 = ContextCompat.getColor(this, android.R.color.holo_green_dark);
            int endColor4 = ContextCompat.getColor(this, android.R.color.holo_red_dark);
            int endColor5 = ContextCompat.getColor(this, android.R.color.holo_orange_dark);

           /* List<Fill> gradientFills = new ArrayList<>();
            gradientFills.add(new Fill(startColor1, endColor1));
            gradientFills.add(new Fill(startColor2, endColor2));
            gradientFills.add(new Fill(startColor3, endColor3));
            gradientFills.add(new Fill(startColor4, endColor4));
            gradientFills.add(new Fill(startColor5, endColor5));*/

            //set1.setFills(gradientFills);
            set1.setColors(ColorTemplate.COLORFUL_COLORS);

            ArrayList<IBarDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1);

            BarData data = new BarData(dataSets);
            data.setValueTextSize(10f);
            data.setValueTypeface(tfLight);
            data.setBarWidth(0.9f);

            chart.setData(data);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.bar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {

            case R.id.actionToggleValues: {
                for (IDataSet set : chart.getData().getDataSets())
                    set.setDrawValues(!set.isDrawValuesEnabled());

                chart.invalidate();
                break;
            }
            case R.id.actionToggleIcons: {
                for (IDataSet set : chart.getData().getDataSets())
                    set.setDrawIcons(!set.isDrawIconsEnabled());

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
            case R.id.actionToggleBarBorders: {
                for (IBarDataSet set : chart.getData().getDataSets())
                    ((BarDataSet) set).setBarBorderWidth(set.getBarBorderWidth() == 1.f ? 0.f : 1.f);

                chart.invalidate();
                break;
            }
            case R.id.animateX: {
                chart.animateX(2000);
                break;
            }
            case R.id.animateY: {
                chart.animateY(2000);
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
        DataOfInfectedPeopleAirportDto dataOfInfectedPeopleperdayDto = gson.fromJson(String.valueOf(sData), DataOfInfectedPeopleAirportDto.class);
        List<DataOfInfectedPeopleAirportResultDto> data = dataOfInfectedPeopleperdayDto.getSearchResults();

        setData(seekBarX.getProgress(), seekBarY.getProgress(),data);
        chart.invalidate();
    }

    @Override
    protected void saveToGallery() {
        saveToGallery(chart, "BarChartActivity");
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {}

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {}

    private final RectF onValueSelectedRectF = new RectF();

    @Override
    public void onValueSelected(Entry e, Highlight h) {

        if (e == null)
            return;

        RectF bounds = onValueSelectedRectF;
        chart.getBarBounds((BarEntry) e, bounds);
        MPPointF position = chart.getPosition(e, AxisDependency.LEFT);

        Log.i("bounds", bounds.toString());
        Log.i("position", position.toString());

        Log.i("x-index",
                "low: " + chart.getLowestVisibleX() + ", high: "
                        + chart.getHighestVisibleX());

        MPPointF.recycleInstance(position);
    }

    @Override
    public void onNothingSelected() { }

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
}
