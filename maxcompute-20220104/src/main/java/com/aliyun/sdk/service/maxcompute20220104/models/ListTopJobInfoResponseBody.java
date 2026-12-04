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
 * {@link ListTopJobInfoResponseBody} extends {@link TeaModel}
 *
 * <p>ListTopJobInfoResponseBody</p>
 */
public class ListTopJobInfoResponseBody extends TeaModel {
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

    private ListTopJobInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTopJobInfoResponseBody create() {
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

        private Builder(ListTopJobInfoResponseBody model) {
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

        public ListTopJobInfoResponseBody build() {
            return new ListTopJobInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTopJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListTopJobInfoResponseBody</p>
     */
    public static class TopJobInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("valueMap")
        private java.util.Map<String, Double> valueMap;

        private TopJobInfoList(Builder builder) {
            this.id = builder.id;
            this.status = builder.status;
            this.valueMap = builder.valueMap;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TopJobInfoList create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return valueMap
         */
        public java.util.Map<String, Double> getValueMap() {
            return this.valueMap;
        }

        public static final class Builder {
            private String id; 
            private String status; 
            private java.util.Map<String, Double> valueMap; 

            private Builder() {
            } 

            private Builder(TopJobInfoList model) {
                this.id = model.id;
                this.status = model.status;
                this.valueMap = model.valueMap;
            } 

            /**
             * id.
             */
            public Builder id(String id) {
                this.id = id;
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
             * valueMap.
             */
            public Builder valueMap(java.util.Map<String, Double> valueMap) {
                this.valueMap = valueMap;
                return this;
            }

            public TopJobInfoList build() {
                return new TopJobInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTopJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListTopJobInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobInfoType")
        private String jobInfoType;

        @com.aliyun.core.annotation.NameInMap("metric")
        private String metric;

        @com.aliyun.core.annotation.NameInMap("topJobInfoList")
        private java.util.List<TopJobInfoList> topJobInfoList;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Data(Builder builder) {
            this.jobInfoType = builder.jobInfoType;
            this.metric = builder.metric;
            this.topJobInfoList = builder.topJobInfoList;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return jobInfoType
         */
        public String getJobInfoType() {
            return this.jobInfoType;
        }

        /**
         * @return metric
         */
        public String getMetric() {
            return this.metric;
        }

        /**
         * @return topJobInfoList
         */
        public java.util.List<TopJobInfoList> getTopJobInfoList() {
            return this.topJobInfoList;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String jobInfoType; 
            private String metric; 
            private java.util.List<TopJobInfoList> topJobInfoList; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.jobInfoType = model.jobInfoType;
                this.metric = model.metric;
                this.topJobInfoList = model.topJobInfoList;
                this.type = model.type;
            } 

            /**
             * jobInfoType.
             */
            public Builder jobInfoType(String jobInfoType) {
                this.jobInfoType = jobInfoType;
                return this;
            }

            /**
             * metric.
             */
            public Builder metric(String metric) {
                this.metric = metric;
                return this;
            }

            /**
             * topJobInfoList.
             */
            public Builder topJobInfoList(java.util.List<TopJobInfoList> topJobInfoList) {
                this.topJobInfoList = topJobInfoList;
                return this;
            }

            /**
             * type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
