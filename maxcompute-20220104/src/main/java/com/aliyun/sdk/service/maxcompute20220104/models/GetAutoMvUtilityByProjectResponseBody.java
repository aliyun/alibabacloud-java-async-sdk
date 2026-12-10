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
 * {@link GetAutoMvUtilityByProjectResponseBody} extends {@link TeaModel}
 *
 * <p>GetAutoMvUtilityByProjectResponseBody</p>
 */
public class GetAutoMvUtilityByProjectResponseBody extends TeaModel {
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

    private GetAutoMvUtilityByProjectResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoMvUtilityByProjectResponseBody create() {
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

        private Builder(GetAutoMvUtilityByProjectResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The benefit summary of automatic materialized views within the specified range.</p>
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
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAutoMvUtilityByProjectResponseBody build() {
            return new GetAutoMvUtilityByProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAutoMvUtilityByProjectResponseBody} extends {@link TeaModel}
     *
     * <p>GetAutoMvUtilityByProjectResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("date")
        @Deprecated
        private String date;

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

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("usedStorage")
        private Double usedStorage;

        @com.aliyun.core.annotation.NameInMap("usedStorageUnit")
        private String usedStorageUnit;

        private Data(Builder builder) {
            this.count = builder.count;
            this.date = builder.date;
            this.savedCalculation = builder.savedCalculation;
            this.savedCalculationPrice = builder.savedCalculationPrice;
            this.savedCalculationPriceUnit = builder.savedCalculationPriceUnit;
            this.savedCalculationUnit = builder.savedCalculationUnit;
            this.savedCu = builder.savedCu;
            this.savedTime = builder.savedTime;
            this.usedStorage = builder.usedStorage;
            this.usedStorageUnit = builder.usedStorageUnit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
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
         * @return savedTime
         */
        public Double getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return usedStorage
         */
        public Double getUsedStorage() {
            return this.usedStorage;
        }

        /**
         * @return usedStorageUnit
         */
        public String getUsedStorageUnit() {
            return this.usedStorageUnit;
        }

        public static final class Builder {
            private Long count; 
            private String date; 
            private Double savedCalculation; 
            private Double savedCalculationPrice; 
            private String savedCalculationPriceUnit; 
            private String savedCalculationUnit; 
            private Double savedCu; 
            private Double savedTime; 
            private Double usedStorage; 
            private String usedStorageUnit; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.count = model.count;
                this.date = model.date;
                this.savedCalculation = model.savedCalculation;
                this.savedCalculationPrice = model.savedCalculationPrice;
                this.savedCalculationPriceUnit = model.savedCalculationPriceUnit;
                this.savedCalculationUnit = model.savedCalculationUnit;
                this.savedCu = model.savedCu;
                this.savedTime = model.savedTime;
                this.usedStorage = model.usedStorage;
                this.usedStorageUnit = model.usedStorageUnit;
            } 

            /**
             * <p>The number of times automatic materialized views are used to accelerate jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> Do not rely on this field. This field is not populated for range summaries.</p>
             * 
             * <strong>example:</strong>
             * <p>null</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>The amount of compute data saved. The unit is specified by savedCalculationUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder savedCalculation(Double savedCalculation) {
                this.savedCalculation = savedCalculation;
                return this;
            }

            /**
             * <p>The compute costs saved. The currency is specified by savedCalculationPriceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder savedCalculationPrice(Double savedCalculationPrice) {
                this.savedCalculationPrice = savedCalculationPrice;
                return this;
            }

            /**
             * <p>The currency of the saved compute costs.</p>
             * 
             * <strong>example:</strong>
             * <p>RMB</p>
             */
            public Builder savedCalculationPriceUnit(String savedCalculationPriceUnit) {
                this.savedCalculationPriceUnit = savedCalculationPriceUnit;
                return this;
            }

            /**
             * <p>The unit of the saved compute data.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder savedCalculationUnit(String savedCalculationUnit) {
                this.savedCalculationUnit = savedCalculationUnit;
                return this;
            }

            /**
             * <p>The amount of compute resources saved by automatic materialized views, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>23.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The job compute time saved, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>4800</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The average storage occupied during the statistical period. The unit is specified by usedStorageUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder usedStorage(Double usedStorage) {
                this.usedStorage = usedStorage;
                return this;
            }

            /**
             * <p>The unit of the average storage usage.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder usedStorageUnit(String usedStorageUnit) {
                this.usedStorageUnit = usedStorageUnit;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
