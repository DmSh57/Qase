package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class TestCaseRq {

    @SerializedName("title")
    @Expose
    String title;
    @SerializedName("status")
    @Expose
    int status;
    @SerializedName("severity")
    @Expose
    int severity;
    @SerializedName("priority")
    @Expose
    int priority;
}
