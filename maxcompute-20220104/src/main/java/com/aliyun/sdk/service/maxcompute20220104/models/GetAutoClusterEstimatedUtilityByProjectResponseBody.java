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
 * {@link GetAutoClusterEstimatedUtilityByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetAutoClusterEstimatedUtilityByProjectResponseBody</p>
 */
public class GetAutoClusterEstimatedUtilityByProjectResponseBody extends TeaModel {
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

    private GetAutoClusterEstimatedUtilityByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterEstimatedUtilityByProjectResponseBody create() {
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

        private Builder(GetAutoClusterEstimatedUtilityByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query results for the estimated benefits of automatic clustering for the project.</p>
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

        public GetAutoClusterEstimatedUtilityByProjectResponseBody build() {
            return new GetAutoClusterEstimatedUtilityByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAutoClusterEstimatedUtilityByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetAutoClusterEstimatedUtilityByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("benefitJobCount")
        private Long benefitJobCount;

        @com.aliyun.core.annotation.NameInMap("cuUsage")
        @Deprecated
        private Double cuUsage;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        @Deprecated
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedShuffle")
        private Double savedShuffle;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        @Deprecated
        private Double savedTime;

        private Data(Builder builder) {
            this.benefitJobCount = builder.benefitJobCount;
            this.cuUsage = builder.cuUsage;
            this.date = builder.date;
            this.savedCu = builder.savedCu;
            this.savedShuffle = builder.savedShuffle;
            this.savedTime = builder.savedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return benefitJobCount
         */
        public Long getBenefitJobCount() {
            return this.benefitJobCount;
        }

        /**
         * @return cuUsage
         */
        public Double getCuUsage() {
            return this.cuUsage;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedShuffle
         */
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        /**
         * @return savedTime
         */
        public Double getSavedTime() {
            return this.savedTime;
        }

        public static final class Builder {
            private Long benefitJobCount; 
            private Double cuUsage; 
            private String date; 
            private Double savedCu; 
            private Double savedShuffle; 
            private Double savedTime; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.benefitJobCount = model.benefitJobCount;
                this.cuUsage = model.cuUsage;
                this.date = model.date;
                this.savedCu = model.savedCu;
                this.savedShuffle = model.savedShuffle;
                this.savedTime = model.savedTime;
            } 

            /**
             * <p>The number of job instances that meet the current conditions and are estimated to benefit from clustering optimization.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder benefitJobCount(Long benefitJobCount) {
                this.benefitJobCount = benefitJobCount;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>48.5</p>
             */
            public Builder cuUsage(Double cuUsage) {
                this.cuUsage = cuUsage;
                return this;
            }

            /**
             * <p>The actual date of the analysis batch used to aggregate the estimated benefits, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20251123</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>8.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The total estimated volume of saved shuffle data for the job instances that meet the conditions, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>9.75</p>
             */
            public Builder savedShuffle(Double savedShuffle) {
                this.savedShuffle = savedShuffle;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on it. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>15.5</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
