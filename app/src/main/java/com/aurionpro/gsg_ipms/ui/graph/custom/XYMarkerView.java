package com.aurionpro.gsg_ipms.ui.graph.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.TextView;

import com.aurionpro.gsg_ipms.R;
import com.aurionpro.gsg_ipms.model.dashboard.CountResultDto;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;

import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Custom implementation of the MarkerView.
 *
 * @author Philipp Jahoda
 */
@SuppressLint("ViewConstructor")
public class XYMarkerView extends MarkerView {

    private final TextView tvContent;
    private final ValueFormatter xAxisValueFormatter;

    private final DecimalFormat format;
    private  ArrayList<CountResultDto> officeLocationgraphList;

    public XYMarkerView(Context context, ValueFormatter xAxisValueFormatter, ArrayList<CountResultDto> officeLocationgraphList) {
        super(context, R.layout.custom_marker_view);
        this.xAxisValueFormatter = xAxisValueFormatter;
        tvContent = findViewById(R.id.tvContent);
        format = new DecimalFormat("###");
        officeLocationgraphList =officeLocationgraphList;
    }
    public XYMarkerView(Context context, ValueFormatter xAxisValueFormatter) {
        super(context, R.layout.custom_marker_view);
        this.xAxisValueFormatter = xAxisValueFormatter;
        tvContent = findViewById(R.id.tvContent);
        format = new DecimalFormat("###");
    }

    // runs every time the MarkerView is redrawn, can be used to update the
    // content (user-interface)
    @Override
    public void refreshContent(Entry e, Highlight highlight) {
      /*  if(officeLocationgraphList !=null) {
            String displayname = officeLocationgraphList.get((int) e.getX()).getName();
            tvContent.setText(String.format(" %s (%s)", format.format((e.getY())), displayname));
        }*/


     // tvContent.setText(String.format(" %s (%s)", format.format((e.getY())),xAxisValueFormatter.getFormattedValue(e.getX())));
        tvContent.setText(String.format(" %s (%s)", format.format((e.getY())),e.getData().toString()));

        super.refreshContent(e, highlight);
    }

    @Override
    public MPPointF getOffset() {
        return new MPPointF(-(getWidth() / 2), -getHeight());
    }
}
