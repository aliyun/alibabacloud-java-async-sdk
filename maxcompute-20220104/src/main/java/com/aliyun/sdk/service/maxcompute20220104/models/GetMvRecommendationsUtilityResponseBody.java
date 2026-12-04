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
 * {@link GetMvRecommendationsUtilityResponseBody} extends {@link TeaModel}
 *
 * <p>GetMvRecommendationsUtilityResponseBody</p>
 */
public class GetMvRecommendationsUtilityResponseBody extends TeaModel {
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

    private GetMvRecommendationsUtilityResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMvRecommendationsUtilityResponseBody create() {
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

        private Builder(GetMvRecommendationsUtilityResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The statistics on jobs and compute volume for materialized view recommendations.</p>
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

        public GetMvRecommendationsUtilityResponseBody build() {
            return new GetMvRecommendationsUtilityResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMvRecommendationsUtilityResponseBody} extends {@link TeaModel}
     *
     * <p>GetMvRecommendationsUtilityResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("calculationRate")
        private Double calculationRate;

        @com.aliyun.core.annotation.NameInMap("costCuRate")
        private Double costCuRate;

        @com.aliyun.core.annotation.NameInMap("cseTotalCalculation")
        private Double cseTotalCalculation;

        @com.aliyun.core.annotation.NameInMap("cseTotalCalculationUnit")
        private String cseTotalCalculationUnit;

        @com.aliyun.core.annotation.NameInMap("ds")
        private String ds;

        @com.aliyun.core.annotation.NameInMap("effectedCalculation")
        private Double effectedCalculation;

        @com.aliyun.core.annotation.NameInMap("effectedCalculationUnit")
        private String effectedCalculationUnit;

        @com.aliyun.core.annotation.NameInMap("effectedCostCu")
        private Double effectedCostCu;

        @com.aliyun.core.annotation.NameInMap("effectedInstanceCount")
        private Long effectedInstanceCount;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("totalCalculation")
        private Double totalCalculation;

        @com.aliyun.core.annotation.NameInMap("totalCalculationUnit")
        private String totalCalculationUnit;

        @com.aliyun.core.annotation.NameInMap("totalCostCu")
        private Double totalCostCu;

        @com.aliyun.core.annotation.NameInMap("totalInstanceCount")
        private Long totalInstanceCount;

        private Data(Builder builder) {
            this.calculationRate = builder.calculationRate;
            this.costCuRate = builder.costCuRate;
            this.cseTotalCalculation = builder.cseTotalCalculation;
            this.cseTotalCalculationUnit = builder.cseTotalCalculationUnit;
            this.ds = builder.ds;
            this.effectedCalculation = builder.effectedCalculation;
            this.effectedCalculationUnit = builder.effectedCalculationUnit;
            this.effectedCostCu = builder.effectedCostCu;
            this.effectedInstanceCount = builder.effectedInstanceCount;
            this.projectName = builder.projectName;
            this.totalCalculation = builder.totalCalculation;
            this.totalCalculationUnit = builder.totalCalculationUnit;
            this.totalCostCu = builder.totalCostCu;
            this.totalInstanceCount = builder.totalInstanceCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return calculationRate
         */
        public Double getCalculationRate() {
            return this.calculationRate;
        }

        /**
         * @return costCuRate
         */
        public Double getCostCuRate() {
            return this.costCuRate;
        }

        /**
         * @return cseTotalCalculation
         */
        public Double getCseTotalCalculation() {
            return this.cseTotalCalculation;
        }

        /**
         * @return cseTotalCalculationUnit
         */
        public String getCseTotalCalculationUnit() {
            return this.cseTotalCalculationUnit;
        }

        /**
         * @return ds
         */
        public String getDs() {
            return this.ds;
        }

        /**
         * @return effectedCalculation
         */
        public Double getEffectedCalculation() {
            return this.effectedCalculation;
        }

        /**
         * @return effectedCalculationUnit
         */
        public String getEffectedCalculationUnit() {
            return this.effectedCalculationUnit;
        }

        /**
         * @return effectedCostCu
         */
        public Double getEffectedCostCu() {
            return this.effectedCostCu;
        }

        /**
         * @return effectedInstanceCount
         */
        public Long getEffectedInstanceCount() {
            return this.effectedInstanceCount;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return totalCalculation
         */
        public Double getTotalCalculation() {
            return this.totalCalculation;
        }

        /**
         * @return totalCalculationUnit
         */
        public String getTotalCalculationUnit() {
            return this.totalCalculationUnit;
        }

        /**
         * @return totalCostCu
         */
        public Double getTotalCostCu() {
            return this.totalCostCu;
        }

        /**
         * @return totalInstanceCount
         */
        public Long getTotalInstanceCount() {
            return this.totalInstanceCount;
        }

        public static final class Builder {
            private Double calculationRate; 
            private Double costCuRate; 
            private Double cseTotalCalculation; 
            private String cseTotalCalculationUnit; 
            private String ds; 
            private Double effectedCalculation; 
            private String effectedCalculationUnit; 
            private Double effectedCostCu; 
            private Long effectedInstanceCount; 
            private String projectName; 
            private Double totalCalculation; 
            private String totalCalculationUnit; 
            private Double totalCostCu; 
            private Long totalInstanceCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.calculationRate = model.calculationRate;
                this.costCuRate = model.costCuRate;
                this.cseTotalCalculation = model.cseTotalCalculation;
                this.cseTotalCalculationUnit = model.cseTotalCalculationUnit;
                this.ds = model.ds;
                this.effectedCalculation = model.effectedCalculation;
                this.effectedCalculationUnit = model.effectedCalculationUnit;
                this.effectedCostCu = model.effectedCostCu;
                this.effectedInstanceCount = model.effectedInstanceCount;
                this.projectName = model.projectName;
                this.totalCalculation = model.totalCalculation;
                this.totalCalculationUnit = model.totalCalculationUnit;
                this.totalCostCu = model.totalCostCu;
                this.totalInstanceCount = model.totalInstanceCount;
            } 

            /**
             * <p>The proportion of the compute volume of jobs that may benefit. Valid values: 0 to 1.</p>
             * 
             * <strong>example:</strong>
             * <p>0.25</p>
             */
            public Builder calculationRate(Double calculationRate) {
                this.calculationRate = calculationRate;
                return this;
            }

            /**
             * <p>The proportion of CU hours consumed by jobs that may benefit. Valid values: 0 to 1.</p>
             * 
             * <strong>example:</strong>
             * <p>0.25</p>
             */
            public Builder costCuRate(Double costCuRate) {
                this.costCuRate = costCuRate;
                return this;
            }

            /**
             * <p>The estimated compute volume required to create all recommended materialized views. For the unit, see cseTotalCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder cseTotalCalculation(Double cseTotalCalculation) {
                this.cseTotalCalculation = cseTotalCalculation;
                return this;
            }

            /**
             * <p>The conversion unit for the estimated compute volume required to create all recommended views.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder cseTotalCalculationUnit(String cseTotalCalculationUnit) {
                this.cseTotalCalculationUnit = cseTotalCalculationUnit;
                return this;
            }

            /**
             * <p>The date of the recommendation statistics, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20261120</p>
             */
            public Builder ds(String ds) {
                this.ds = ds;
                return this;
            }

            /**
             * <p>The compute volume of jobs that may benefit. For the unit, see effectedCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder effectedCalculation(Double effectedCalculation) {
                this.effectedCalculation = effectedCalculation;
                return this;
            }

            /**
             * <p>The conversion unit for the compute volume of jobs that may benefit.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder effectedCalculationUnit(String effectedCalculationUnit) {
                this.effectedCalculationUnit = effectedCalculationUnit;
                return this;
            }

            /**
             * <p>The compute resource usage consumed by jobs that may benefit, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>125</p>
             */
            public Builder effectedCostCu(Double effectedCostCu) {
                this.effectedCostCu = effectedCostCu;
                return this;
            }

            /**
             * <p>The number of job instances that may benefit from materialized view recommendations.</p>
             * 
             * <strong>example:</strong>
             * <p>25</p>
             */
            public Builder effectedInstanceCount(Long effectedInstanceCount) {
                this.effectedInstanceCount = effectedInstanceCount;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated for tenant-level aggregation.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The compute volume of jobs within the statistical scope. For the unit, see totalCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder totalCalculation(Double totalCalculation) {
                this.totalCalculation = totalCalculation;
                return this;
            }

            /**
             * <p>The conversion unit for the total compute volume.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder totalCalculationUnit(String totalCalculationUnit) {
                this.totalCalculationUnit = totalCalculationUnit;
                return this;
            }

            /**
             * <p>The compute resource usage consumed by jobs, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>500</p>
             */
            public Builder totalCostCu(Double totalCostCu) {
                this.totalCostCu = totalCostCu;
                return this;
            }

            /**
             * <p>The number of job instances within the statistical scope.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalInstanceCount(Long totalInstanceCount) {
                this.totalInstanceCount = totalInstanceCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
