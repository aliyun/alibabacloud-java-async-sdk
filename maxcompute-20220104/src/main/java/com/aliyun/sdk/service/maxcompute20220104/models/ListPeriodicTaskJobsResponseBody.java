// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListPeriodicTaskJobsResponseBody} extends {@link TeaModel}
 *
 * <p>ListPeriodicTaskJobsResponseBody</p>
 */
public class ListPeriodicTaskJobsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListPeriodicTaskJobsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPeriodicTaskJobsResponseBody create() {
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
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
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

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListPeriodicTaskJobsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * errorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * errorMsg.
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * httpCode.
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListPeriodicTaskJobsResponseBody build() {
            return new ListPeriodicTaskJobsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPeriodicTaskJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListPeriodicTaskJobsResponseBody</p>
     */
    public static class DataList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endAtTime")
        private Long endAtTime;

        @com.aliyun.core.annotation.NameInMap("instId")
        private String instId;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("submittedAtTime")
        private Long submittedAtTime;

        private DataList(Builder builder) {
            this.endAtTime = builder.endAtTime;
            this.instId = builder.instId;
            this.status = builder.status;
            this.submittedAtTime = builder.submittedAtTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataList create() {
            return builder().build();
        }

        /**
         * @return endAtTime
         */
        public Long getEndAtTime() {
            return this.endAtTime;
        }

        /**
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return submittedAtTime
         */
        public Long getSubmittedAtTime() {
            return this.submittedAtTime;
        }

        public static final class Builder {
            private Long endAtTime; 
            private String instId; 
            private String status; 
            private Long submittedAtTime; 

            private Builder() {
            } 

            private Builder(DataList model) {
                this.endAtTime = model.endAtTime;
                this.instId = model.instId;
                this.status = model.status;
                this.submittedAtTime = model.submittedAtTime;
            } 

            /**
             * endAtTime.
             */
            public Builder endAtTime(Long endAtTime) {
                this.endAtTime = endAtTime;
                return this;
            }

            /**
             * instId.
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * submittedAtTime.
             */
            public Builder submittedAtTime(Long submittedAtTime) {
                this.submittedAtTime = submittedAtTime;
                return this;
            }

            public DataList build() {
                return new DataList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPeriodicTaskJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListPeriodicTaskJobsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataList")
        private java.util.List<DataList> dataList;

        @com.aliyun.core.annotation.NameInMap("marker")
        private String marker;

        @com.aliyun.core.annotation.NameInMap("maxItem")
        private Integer maxItem;

        private Data(Builder builder) {
            this.dataList = builder.dataList;
            this.marker = builder.marker;
            this.maxItem = builder.maxItem;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return dataList
         */
        public java.util.List<DataList> getDataList() {
            return this.dataList;
        }

        /**
         * @return marker
         */
        public String getMarker() {
            return this.marker;
        }

        /**
         * @return maxItem
         */
        public Integer getMaxItem() {
            return this.maxItem;
        }

        public static final class Builder {
            private java.util.List<DataList> dataList; 
            private String marker; 
            private Integer maxItem; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.dataList = model.dataList;
                this.marker = model.marker;
                this.maxItem = model.maxItem;
            } 

            /**
             * dataList.
             */
            public Builder dataList(java.util.List<DataList> dataList) {
                this.dataList = dataList;
                return this;
            }

            /**
             * marker.
             */
            public Builder marker(String marker) {
                this.marker = marker;
                return this;
            }

            /**
             * maxItem.
             */
            public Builder maxItem(Integer maxItem) {
                this.maxItem = maxItem;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
