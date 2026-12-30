package com.aurionpro.gsg_ipms.model.viewpo;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.lifecycle.LiveData;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ViewPodtoLiveData extends LiveData<ViewPodtoLiveData> implements Parcelable {

    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("messages")
    @Expose
    private String messages;
    @SerializedName("searchResults")
    @Expose
    private List<SearchResult> searchResults = null;
    @SerializedName("searchCount")
    @Expose
    private Integer searchCount;


    public ViewPodtoLiveData() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessages() {
        return messages;
    }

    public void setMessages(String messages) {
        this.messages = messages;
    }

    public List<SearchResult> getSearchResults() {
        return searchResults;
    }

    public void setSearchResults(List<SearchResult> searchResults) {
        this.searchResults = searchResults;
    }

    public Integer getSearchCount() {
        return searchCount;
    }

    public void setSearchCount(Integer searchCount) {
        this.searchCount = searchCount;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(status);
        parcel.writeString(messages);
        if (searchCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(searchCount);
        }
        parcel.writeList(searchResults);
    }

    protected ViewPodtoLiveData(Parcel in) {
        status = in.readString();

        messages = in.readString();
        if (in.readByte() == 0) {
        searchCount = null;
    } else {
        searchCount = in.readInt();
    }
        searchResults = in.readArrayList(null/*SearchResult.class.getClassLoader()*/);
    }

    public static final Creator<ViewPodtoLiveData> CREATOR = new Creator<ViewPodtoLiveData>() {
        @Override
        public ViewPodtoLiveData createFromParcel(Parcel in) {
            return new ViewPodtoLiveData(in);
        }

        @Override
        public ViewPodtoLiveData[] newArray(int size) {
            return new ViewPodtoLiveData[size];
        }
    };

}
