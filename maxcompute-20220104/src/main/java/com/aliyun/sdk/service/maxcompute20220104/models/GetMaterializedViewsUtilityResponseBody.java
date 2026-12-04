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
 * {@link GetMaterializedViewsUtilityResponseBody} extends {@link TeaModel}
 *
 * <p>GetMaterializedViewsUtilityResponseBody</p>
 */
public class GetMaterializedViewsUtilityResponseBody extends TeaModel {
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

    private GetMaterializedViewsUtilityResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewsUtilityResponseBody create() {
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

        private Builder(GetMaterializedViewsUtilityResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The summary results of materialized view benefits.</p>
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

        public GetMaterializedViewsUtilityResponseBody build() {
            return new GetMaterializedViewsUtilityResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMaterializedViewsUtilityResponseBody} extends {@link TeaModel}
     *
     * <p>GetMaterializedViewsUtilityResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ds")
        private String ds;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("savedCalculation")
        private Double savedCalculation;

        @com.aliyun.core.annotation.NameInMap("savedCalculationPrice")
        private Double savedCalculationPrice;

        @com.aliyun.core.annotation.NameInMap("savedCalculationPriceUnit")
        private String savedCalculationPriceUnit;

        @com.aliyun.core.annotation.NameInMap("savedCalculationUnit")
        private String savedCalculationUnit;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedPrice")
        private Double savedPrice;

        @com.aliyun.core.annotation.NameInMap("savedPriceUnit")
        private String savedPriceUnit;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("savedTimeUnit")
        private String savedTimeUnit;

        @com.aliyun.core.annotation.NameInMap("usageNum")
        private Long usageNum;

        private Data(Builder builder) {
            this.ds = builder.ds;
            this.projectName = builder.projectName;
            this.savedCalculation = builder.savedCalculation;
            this.savedCalculationPrice = builder.savedCalculationPrice;
            this.savedCalculationPriceUnit = builder.savedCalculationPriceUnit;
            this.savedCalculationUnit = builder.savedCalculationUnit;
            this.savedCu = builder.savedCu;
            this.savedPrice = builder.savedPrice;
            this.savedPriceUnit = builder.savedPriceUnit;
            this.savedTime = builder.savedTime;
            this.savedTimeUnit = builder.savedTimeUnit;
            this.usageNum = builder.usageNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return ds
         */
        public String getDs() {
            return this.ds;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return savedCalculation
         */
        public Double getSavedCalculation() {
            return this.savedCalculation;
        }

        /**
         * @return savedCalculationPrice
         */
        public Double getSavedCalculationPrice() {
            return this.savedCalculationPrice;
        }

        /**
         * @return savedCalculationPriceUnit
         */
        public String getSavedCalculationPriceUnit() {
            return this.savedCalculationPriceUnit;
        }

        /**
         * @return savedCalculationUnit
         */
        public String getSavedCalculationUnit() {
            return this.savedCalculationUnit;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedPrice
         */
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        /**
         * @return savedPriceUnit
         */
        public String getSavedPriceUnit() {
            return this.savedPriceUnit;
        }

        /**
         * @return savedTime
         */
        public Double getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return savedTimeUnit
         */
        public String getSavedTimeUnit() {
            return this.savedTimeUnit;
        }

        /**
         * @return usageNum
         */
        public Long getUsageNum() {
            return this.usageNum;
        }

        public static final class Builder {
            private String ds; 
            private String projectName; 
            private Double savedCalculation; 
            private Double savedCalculationPrice; 
            private String savedCalculationPriceUnit; 
            private String savedCalculationUnit; 
            private Double savedCu; 
            private Double savedPrice; 
            private String savedPriceUnit; 
            private Double savedTime; 
            private String savedTimeUnit; 
            private Long usageNum; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.ds = model.ds;
                this.projectName = model.projectName;
                this.savedCalculation = model.savedCalculation;
                this.savedCalculationPrice = model.savedCalculationPrice;
                this.savedCalculationPriceUnit = model.savedCalculationPriceUnit;
                this.savedCalculationUnit = model.savedCalculationUnit;
                this.savedCu = model.savedCu;
                this.savedPrice = model.savedPrice;
                this.savedPriceUnit = model.savedPriceUnit;
                this.savedTime = model.savedTime;
                this.savedTimeUnit = model.savedTimeUnit;
                this.usageNum = model.usageNum;
            } 

            /**
             * <p>The date of benefit statistics, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20261124</p>
             */
            public Builder ds(String ds) {
                this.ds = ds;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> A single project name is not populated during summarization.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The saved computing volume. For the unit, see savedCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder savedCalculation(Double savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The estimated computing costs based on the saved computing volume. For the currency, see savedCalculationPriceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>1.5</p>
             */
            public Builder savedCalculationPrice(Double savedCalculationPrice) {
                this.savedCalculationPrice = savedCalculationPrice;
                return this;
            }

            /**
             * <p>The currency of the estimated saved computing costs. Valid values:</p>
             * <ul>
             * <li>RMB: Chinese yuan.</li>
             * <li>DOLLAR: US dollar.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>RMB</p>
             */
            public Builder savedCalculationPriceUnit(String savedCalculationPriceUnit) {
                this.savedCalculationPriceUnit = savedCalculationPriceUnit;
                return this;
            }

            /**
             * <p>The unit of the computing volume. Valid values: B, KB, MB, GB, TB, and PB.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder savedCalculationUnit(String savedCalculationUnit) {
                this.savedCalculationUnit = savedCalculationUnit;
                return this;
            }

            /**
             * <p>The saved usage of compute resources, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>14.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The backend does not populate this field. For the estimated saved computing costs, see savedCalculationPrice.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder savedPrice(Double savedPrice) {
                this.savedPrice = savedPrice;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> The backend does not populate this field. For the currency, see savedCalculationPriceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder savedPriceUnit(String savedPriceUnit) {
                this.savedPriceUnit = savedPriceUnit;
                return this;
            }

            /**
             * <p>The saved computing duration of jobs. For the unit, see savedTimeUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The duration unit. Valid values:</p>
             * <ul>
             * <li>s: seconds.</li>
             * <li>m: minutes.</li>
             * <li>h: hours.</li>
             * <li>d: days.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>m</p>
             */
            public Builder savedTimeUnit(String savedTimeUnit) {
                this.savedTimeUnit = savedTimeUnit;
                return this;
            }

            /**
             * <p>The number of times the materialized view is used by jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>36</p>
             */
            public Builder usageNum(Long usageNum) {
                this.usageNum = usageNum;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
