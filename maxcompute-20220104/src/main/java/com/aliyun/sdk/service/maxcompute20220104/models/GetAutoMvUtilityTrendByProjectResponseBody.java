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
 * {@link GetAutoMvUtilityTrendByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetAutoMvUtilityTrendByProjectResponseBody</p>
 */
public class GetAutoMvUtilityTrendByProjectResponseBody extends TeaModel {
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

    private GetAutoMvUtilityTrendByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoMvUtilityTrendByProjectResponseBody create() {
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

        private Builder(GetAutoMvUtilityTrendByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The metric time series and related projects.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAutoMvUtilityTrendByProjectResponseBody build() {
            return new GetAutoMvUtilityTrendByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAutoMvUtilityTrendByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetAutoMvUtilityTrendByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("data")
        private java.util.Map<String, Double> data;

        @com.aliyun.core.annotation.NameInMap("isAccumulate")
        private Boolean isAccumulate;

        @com.aliyun.core.annotation.NameInMap("projects")
        private java.util.List<String> projects;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        private Data(Builder builder) {
            this.data = builder.data;
            this.isAccumulate = builder.isAccumulate;
            this.projects = builder.projects;
            this.type = builder.type;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.Map<String, Double> getData() {
            return this.data;
        }

        /**
         * @return isAccumulate
         */
        public Boolean getIsAccumulate() {
            return this.isAccumulate;
        }

        /**
         * @return projects
         */
        public java.util.List<String> getProjects() {
            return this.projects;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        public static final class Builder {
            private java.util.Map<String, Double> data; 
            private Boolean isAccumulate; 
            private java.util.List<String> projects; 
            private String type; 
            private String unit; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.data = model.data;
                this.isAccumulate = model.isAccumulate;
                this.projects = model.projects;
                this.type = model.type;
                this.unit = model.unit;
            } 

            /**
             * <p>The mapping of metrics aggregated by day. The key is the UNIX timestamp in seconds for the statistical day, and the value is the daily metric or cumulative value.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;1767225600&quot;:12}</p>
             */
            public Builder data(java.util.Map<String, Double> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>Indicates whether cumulative display is selected for the request. For costStorage, daily values are always returned.</p>
             */
            public Builder isAccumulate(Boolean isAccumulate) {
                this.isAccumulate = isAccumulate;
                return this;
            }

            /**
             * <p>The list of projects. A tenant-level query returns the ranking of projects related to the metrics. If a specific project is specified, only that project is returned.</p>
             */
            public Builder projects(java.util.List<String> projects) {
                this.projects = projects;
                return this;
            }

            /**
             * <p>The trend metric used for the query.</p>
             * 
             * <strong>example:</strong>
             * <p>count</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The unit of the metric value. Capacity units are used for compute and storage volumes, and currency is used for costs. This field may be omitted for other metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
