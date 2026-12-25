// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link GetDataTrackJobDegreeResponseBody} extends {@link TeaModel}
 *
 * <p>GetDataTrackJobDegreeResponseBody</p>
 */
public class GetDataTrackJobDegreeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("JobDegree")
    private JobDegree jobDegree;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetDataTrackJobDegreeResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.jobDegree = builder.jobDegree;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDataTrackJobDegreeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return jobDegree
     */
    public JobDegree getJobDegree() {
        return this.jobDegree;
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
        private String errorCode; 
        private String errorMessage; 
        private JobDegree jobDegree; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetDataTrackJobDegreeResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.jobDegree = model.jobDegree;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The task progress details.</p>
         */
        public Builder jobDegree(JobDegree jobDegree) {
            this.jobDegree = jobDegree;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C51420E3-144A-4A94-B473-8662FCF4AD10</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request succeeded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request succeeded.</li>
         * <li><strong>false</strong>: The request failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetDataTrackJobDegreeResponseBody build() {
            return new GetDataTrackJobDegreeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDataTrackJobDegreeResponseBody} extends {@link TeaModel}
     *
     * <p>GetDataTrackJobDegreeResponseBody</p>
     */
    public static class JobDegree extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DownloadCompletionDegree")
        private Double downloadCompletionDegree;

        @com.aliyun.core.annotation.NameInMap("FilterCompletionDegree")
        private Double filterCompletionDegree;

        @com.aliyun.core.annotation.NameInMap("JobStatus")
        private String jobStatus;

        @com.aliyun.core.annotation.NameInMap("ListCompletionDegree")
        private Double listCompletionDegree;

        @com.aliyun.core.annotation.NameInMap("StatusDesc")
        private String statusDesc;

        private JobDegree(Builder builder) {
            this.downloadCompletionDegree = builder.downloadCompletionDegree;
            this.filterCompletionDegree = builder.filterCompletionDegree;
            this.jobStatus = builder.jobStatus;
            this.listCompletionDegree = builder.listCompletionDegree;
            this.statusDesc = builder.statusDesc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobDegree create() {
            return builder().build();
        }

        /**
         * @return downloadCompletionDegree
         */
        public Double getDownloadCompletionDegree() {
            return this.downloadCompletionDegree;
        }

        /**
         * @return filterCompletionDegree
         */
        public Double getFilterCompletionDegree() {
            return this.filterCompletionDegree;
        }

        /**
         * @return jobStatus
         */
        public String getJobStatus() {
            return this.jobStatus;
        }

        /**
         * @return listCompletionDegree
         */
        public Double getListCompletionDegree() {
            return this.listCompletionDegree;
        }

        /**
         * @return statusDesc
         */
        public String getStatusDesc() {
            return this.statusDesc;
        }

        public static final class Builder {
            private Double downloadCompletionDegree; 
            private Double filterCompletionDegree; 
            private String jobStatus; 
            private Double listCompletionDegree; 
            private String statusDesc; 

            private Builder() {
            } 

            private Builder(JobDegree model) {
                this.downloadCompletionDegree = model.downloadCompletionDegree;
                this.filterCompletionDegree = model.filterCompletionDegree;
                this.jobStatus = model.jobStatus;
                this.listCompletionDegree = model.listCompletionDegree;
                this.statusDesc = model.statusDesc;
            } 

            /**
             * <p>The progress of downloading log files. The progress value ranges from 0 to 1. A value of 1 indicates that the log files have been downloaded.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder downloadCompletionDegree(Double downloadCompletionDegree) {
                this.downloadCompletionDegree = downloadCompletionDegree;
                return this;
            }

            /**
             * <p>The progress of parsing log files. The progress value ranges from 0 to 1. A value of 1 indicates that the log files have been parsed.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder filterCompletionDegree(Double filterCompletionDegree) {
                this.filterCompletionDegree = filterCompletionDegree;
                return this;
            }

            /**
             * <p>The status of the data tracking task. Valid values:</p>
             * <ul>
             * <li><strong>INIT</strong>: The task is being initialized.</li>
             * <li><strong>LISTING</strong>: The task is retrieving the binary log list.</li>
             * <li><strong>LIST_SUCCESS</strong>: The binary log list has been retrieved.</li>
             * <li><strong>DOWNLOADING</strong>: The task is downloading binary logs.</li>
             * <li><strong>DOWNLOAD_FAIL</strong>: The binary log download failed.</li>
             * <li><strong>DOWNLOAD_SUCCESS</strong>: The binary log download is complete.</li>
             * <li><strong>FILTERING</strong>: The task is parsing binary logs.</li>
             * <li><strong>FILTER_FAIL</strong>: The binary log parsing failed.</li>
             * <li><strong>FILTER_SUCCESS</strong>: The binary log parsing is complete.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FILTER_SUCCESS</p>
             */
            public Builder jobStatus(String jobStatus) {
                this.jobStatus = jobStatus;
                return this;
            }

            /**
             * <p>The progress of log retrieval. The progress value ranges from 0 to 1. A value of 1 indicates that log processing is complete.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder listCompletionDegree(Double listCompletionDegree) {
                this.listCompletionDegree = listCompletionDegree;
                return this;
            }

            /**
             * <p>The status description.</p>
             * 
             * <strong>example:</strong>
             * <p>searching success</p>
             */
            public Builder statusDesc(String statusDesc) {
                this.statusDesc = statusDesc;
                return this;
            }

            public JobDegree build() {
                return new JobDegree(this);
            } 

        } 

    }
}
