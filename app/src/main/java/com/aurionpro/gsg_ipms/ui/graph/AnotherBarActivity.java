
package com.aurionpro.gsg_ipms.ui.graph;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailDto;
import com.aurionpro.gsg_ipms.model.passenger.TravellerDetailsResultDto;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.XAxis.XAxisPosition;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AnotherBarActivity extends DemoBase implements OnSeekBarChangeListener {

    private BarChart chart;
    private SeekBar seekBarX, seekBarY;
    private TextView tvX, tvY;
    private String[] mMonths = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /*getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
        setContentView(R.layout.activity_barchart);

        setTitle("AnotherBarActivity");

        tvX = findViewById(R.id.tvXMax);
        tvY = findViewById(R.id.tvYMax);
        gson_data();
        seekBarX = findViewById(R.id.seekBar1);
        seekBarX.setOnSeekBarChangeListener(this);

        seekBarY = findViewById(R.id.seekBar2);
        seekBarY.setOnSeekBarChangeListener(this);

        chart = findViewById(R.id.chart1);

        chart.getDescription().setEnabled(true);

        // if more than 60 entries are displayed in the chart, no values will be
        // drawn
        chart.setMaxVisibleValueCount(60);

        // scaling can now only be done on x- and y-axis separately
        chart.setPinchZoom(false);
        chart.setScaleEnabled(false);

        chart.setDrawBarShadow(false);
        chart.setDrawGridBackground(false);

        XAxis xAxis = chart.getXAxis();
        xAxis.setPosition(XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                // return String.valueOf((int) value);
                return mMonths[(int) value % mMonths.length];
            }
        });
        xAxis.setDrawGridLines(false);

        chart.getAxisLeft().setDrawGridLines(false);

        // setting data
        seekBarX.setProgress(10);
        seekBarY.setProgress(100);

        // add a nice and smooth animation
        chart.animateY(1500);

        chart.getLegend().setEnabled(true);
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

        tvX.setText(String.valueOf(seekBarX.getProgress()));
        tvY.setText(String.valueOf(seekBarY.getProgress()));

        ArrayList<BarEntry> values = new ArrayList<>();

       /* for (int i = 0; i < seekBarX.getProgress(); i++) {
            float multi = (seekBarY.getProgress() + 1);
            float val = (float) (Math.random() * multi) + multi / 3;
            values.add(new BarEntry(i, val));
        }*/
        int j=0;
        mMonths = new String[distinct.size()];
        for (String s: distinct) {
            System.out.println(j + ": " + Collections.frequency(list, s));
            values.add(new BarEntry(j, Collections.frequency(list, s),s));
            mMonths[j] =s;
            j++;
        }


         BarDataSet set1;

        if (chart.getData() != null &&
                chart.getData().getDataSetCount() > 0) {
            set1 = (BarDataSet) chart.getData().getDataSetByIndex(0);
            set1.setValues(values);
            chart.getData().notifyDataChanged();
            chart.notifyDataSetChanged();
        } else {
            set1 = new BarDataSet(values, "INDI");
            set1.setColors(ColorTemplate.VORDIPLOM_COLORS);
            set1.setDrawValues(false);

            ArrayList<IBarDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1);
            BarData data = new BarData(dataSets);
            chart.setData(data);
            chart.setFitBars(true);
        }

        chart.invalidate();

        for (IDataSet set : chart.getData().getDataSets())
            set.setDrawValues(!set.isDrawValuesEnabled());
        chart.invalidate();
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.bar, menu);
        menu.removeItem(R.id.actionToggleIcons);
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

            case R.id.actionToggleHighlight: {

                if(chart.getData() != null) {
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
                    ((BarDataSet)set).setBarBorderWidth(set.getBarBorderWidth() == 1.f ? 0.f : 1.f);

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
    protected void saveToGallery() {
        saveToGallery(chart, "AnotherBarActivity");
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {}

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {}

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
}
