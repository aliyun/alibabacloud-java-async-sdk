// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link SubmitCspmAiReportResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitCspmAiReportResponseBody</p>
 */
public class SubmitCspmAiReportResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SubmitCspmAiReportResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitCspmAiReportResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SubmitCspmAiReportResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code of the API call. A value of 200 indicates success. If the call fails, an error code is returned, such as InvalidParam (invalid parameter) or InternalError (internal system error).</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The information about the report task. This parameter is returned after the task is submitted and includes the report ID, initial status, and generation mode.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. Alibaba Cloud generates a unique identifier for each request to help you troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>CB03A801-7A37-5686-8DC2-0B2A5E8B0011</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. Valid values:</p>
         * <ul>
         * <li>true: The call is successful.</li>
         * <li>false: The call fails. If the call fails, the Code and Message parameters return the error code and error message.</li>
         * </ul>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SubmitCspmAiReportResponseBody build() {
            return new SubmitCspmAiReportResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitCspmAiReportResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitCspmAiReportResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ReportId")
        private String reportId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Data(Builder builder) {
            this.createdTime = builder.createdTime;
            this.mode = builder.mode;
            this.reportId = builder.reportId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return reportId
         */
        public String getReportId() {
            return this.reportId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Long createdTime; 
            private String mode; 
            private String reportId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createdTime = model.createdTime;
                this.mode = model.mode;
                this.reportId = model.reportId;
                this.status = model.status;
            } 

            /**
             * <p>The reserved field. The server in the current version does not return this field, and the value is always empty.</p>
             * 
             * <strong>example:</strong>
             * <p>1779182000000</p>
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The report generation pattern, which serves as an echo request for the Mode parameter. Currently, only HISTORY_DATA (generates a report based on historical check data) is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>HISTORY_DATA</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The ID of the report, which is the unique identifier of the report task. The value is a 32-character hexadecimal string (a UUID without hyphens). You can use this ID to query the report by calling ListCspmAiReportHistory or export the report by calling ExportCspmAiReport.</p>
             * 
             * <strong>example:</strong>
             * <p>e25d171bf21a487b819a96d607641e36</p>
             */
            public Builder reportId(String reportId) {
                this.reportId = reportId;
                return this;
            }

            /**
             * <p>The status of the report task (the value displayed externally). Valid values:</p>
             * <ul>
             * <li><strong>PROCESSING</strong>: The task is being processed.</li>
             * <li><strong>SUCCESS</strong>: The report is generated.</li>
             * <li><strong>FAILED</strong>: The task failed, including timeouts.
             * When the submission API returns a response, the task is just created, and this field is always PROCESSING. To query the final status, call ListCspmAiReportHistory.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PROCESSING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
