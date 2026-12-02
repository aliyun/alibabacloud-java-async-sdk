// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link GetGitStatusResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetGitStatusResultResponseBody</p>
 */
public class GetGitStatusResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetGitStatusResultResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGitStatusResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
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
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private Integer httpCode; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetGitStatusResultResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result of the Git status asynchronous operation.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error code. This parameter is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The business error message. This parameter is not empty when success is false, and is empty when success is true.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The business status code, which is always 200. The success parameter indicates whether the business request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the business request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetGitStatusResultResponseBody build() {
            return new GetGitStatusResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetGitStatusResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetGitStatusResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("diffs")
        private java.util.Map<String, java.util.List<DataDiffsValue>> diffs;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("statusSuccess")
        private Boolean statusSuccess;

        @com.aliyun.core.annotation.NameInMap("ticketStatus")
        private String ticketStatus;

        private Data(Builder builder) {
            this.diffs = builder.diffs;
            this.message = builder.message;
            this.statusSuccess = builder.statusSuccess;
            this.ticketStatus = builder.ticketStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return diffs
         */
        public java.util.Map<String, java.util.List<DataDiffsValue>> getDiffs() {
            return this.diffs;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return statusSuccess
         */
        public Boolean getStatusSuccess() {
            return this.statusSuccess;
        }

        /**
         * @return ticketStatus
         */
        public String getTicketStatus() {
            return this.ticketStatus;
        }

        public static final class Builder {
            private java.util.Map<String, java.util.List<DataDiffsValue>> diffs; 
            private String message; 
            private Boolean statusSuccess; 
            private String ticketStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.diffs = model.diffs;
                this.message = model.message;
                this.statusSuccess = model.statusSuccess;
                this.ticketStatus = model.ticketStatus;
            } 

            /**
             * <p>The diff content between the local and remote repositories. The key is the diff type (ADD, MODIFY, DELETE, RENAME, or COPY), and the value is the list of diff files of this type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ADD&quot;: []}</p>
             */
            public Builder diffs(java.util.Map<String, java.util.List<DataDiffsValue>> diffs) {
                this.diffs = diffs;
                return this;
            }

            /**
             * <p>The status operation message.</p>
             * 
             * <strong>example:</strong>
             * <p>Current ticket status is EXECUTING, please wait</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the Git status query is successful.</p>
             */
            public Builder statusSuccess(Boolean statusSuccess) {
                this.statusSuccess = statusSuccess;
                return this;
            }

            /**
             * <p>The ticket status. Valid values: EXECUTING, FINISHED, and FAILED.</p>
             * 
             * <strong>example:</strong>
             * <p>EXECUTING</p>
             */
            public Builder ticketStatus(String ticketStatus) {
                this.ticketStatus = ticketStatus;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
