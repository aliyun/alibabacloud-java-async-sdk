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
 * {@link GetStorageSuggestionEstimateSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>GetStorageSuggestionEstimateSummaryResponseBody</p>
 */
public class GetStorageSuggestionEstimateSummaryResponseBody extends TeaModel {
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

    private GetStorageSuggestionEstimateSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionEstimateSummaryResponseBody create() {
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

        private Builder(GetStorageSuggestionEstimateSummaryResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The estimation summary for the specified project. If computation is in progress, a comment is returned.</p>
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
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API calls.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetStorageSuggestionEstimateSummaryResponseBody build() {
            return new GetStorageSuggestionEstimateSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetStorageSuggestionEstimateSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionEstimateSummaryResponseBody</p>
     */
    public static class StorageCostInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("costInputAmountPrice")
        private Double costInputAmountPrice;

        @com.aliyun.core.annotation.NameInMap("inputAmount")
        private Double inputAmount;

        @com.aliyun.core.annotation.NameInMap("inputAmountPrice")
        private Double inputAmountPrice;

        @com.aliyun.core.annotation.NameInMap("inputAmountUnit")
        private String inputAmountUnit;

        @com.aliyun.core.annotation.NameInMap("price")
        private Double price;

        @com.aliyun.core.annotation.NameInMap("priceUnit")
        private String priceUnit;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedPrice")
        private Double savedPrice;

        @com.aliyun.core.annotation.NameInMap("size")
        private Double size;

        @com.aliyun.core.annotation.NameInMap("suggestedInputAmount")
        private Double suggestedInputAmount;

        @com.aliyun.core.annotation.NameInMap("suggestedInputAmountPrice")
        private Double suggestedInputAmountPrice;

        @com.aliyun.core.annotation.NameInMap("suggestedInputAmountUnit")
        private String suggestedInputAmountUnit;

        @com.aliyun.core.annotation.NameInMap("suggestedPrice")
        private Double suggestedPrice;

        @com.aliyun.core.annotation.NameInMap("suggestedSize")
        private Double suggestedSize;

        @com.aliyun.core.annotation.NameInMap("suggestedUnit")
        private String suggestedUnit;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        private StorageCostInfoList(Builder builder) {
            this.costInputAmountPrice = builder.costInputAmountPrice;
            this.inputAmount = builder.inputAmount;
            this.inputAmountPrice = builder.inputAmountPrice;
            this.inputAmountUnit = builder.inputAmountUnit;
            this.price = builder.price;
            this.priceUnit = builder.priceUnit;
            this.project = builder.project;
            this.savedPrice = builder.savedPrice;
            this.size = builder.size;
            this.suggestedInputAmount = builder.suggestedInputAmount;
            this.suggestedInputAmountPrice = builder.suggestedInputAmountPrice;
            this.suggestedInputAmountUnit = builder.suggestedInputAmountUnit;
            this.suggestedPrice = builder.suggestedPrice;
            this.suggestedSize = builder.suggestedSize;
            this.suggestedUnit = builder.suggestedUnit;
            this.type = builder.type;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StorageCostInfoList create() {
            return builder().build();
        }

        /**
         * @return costInputAmountPrice
         */
        public Double getCostInputAmountPrice() {
            return this.costInputAmountPrice;
        }

        /**
         * @return inputAmount
         */
        public Double getInputAmount() {
            return this.inputAmount;
        }

        /**
         * @return inputAmountPrice
         */
        public Double getInputAmountPrice() {
            return this.inputAmountPrice;
        }

        /**
         * @return inputAmountUnit
         */
        public String getInputAmountUnit() {
            return this.inputAmountUnit;
        }

        /**
         * @return price
         */
        public Double getPrice() {
            return this.price;
        }

        /**
         * @return priceUnit
         */
        public String getPriceUnit() {
            return this.priceUnit;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedPrice
         */
        public Double getSavedPrice() {
            return this.savedPrice;
        }

        /**
         * @return size
         */
        public Double getSize() {
            return this.size;
        }

        /**
         * @return suggestedInputAmount
         */
        public Double getSuggestedInputAmount() {
            return this.suggestedInputAmount;
        }

        /**
         * @return suggestedInputAmountPrice
         */
        public Double getSuggestedInputAmountPrice() {
            return this.suggestedInputAmountPrice;
        }

        /**
         * @return suggestedInputAmountUnit
         */
        public String getSuggestedInputAmountUnit() {
            return this.suggestedInputAmountUnit;
        }

        /**
         * @return suggestedPrice
         */
        public Double getSuggestedPrice() {
            return this.suggestedPrice;
        }

        /**
         * @return suggestedSize
         */
        public Double getSuggestedSize() {
            return this.suggestedSize;
        }

        /**
         * @return suggestedUnit
         */
        public String getSuggestedUnit() {
            return this.suggestedUnit;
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
            private Double costInputAmountPrice; 
            private Double inputAmount; 
            private Double inputAmountPrice; 
            private String inputAmountUnit; 
            private Double price; 
            private String priceUnit; 
            private String project; 
            private Double savedPrice; 
            private Double size; 
            private Double suggestedInputAmount; 
            private Double suggestedInputAmountPrice; 
            private String suggestedInputAmountUnit; 
            private Double suggestedPrice; 
            private Double suggestedSize; 
            private String suggestedUnit; 
            private String type; 
            private String unit; 

            private Builder() {
            } 

            private Builder(StorageCostInfoList model) {
                this.costInputAmountPrice = model.costInputAmountPrice;
                this.inputAmount = model.inputAmount;
                this.inputAmountPrice = model.inputAmountPrice;
                this.inputAmountUnit = model.inputAmountUnit;
                this.price = model.price;
                this.priceUnit = model.priceUnit;
                this.project = model.project;
                this.savedPrice = model.savedPrice;
                this.size = model.size;
                this.suggestedInputAmount = model.suggestedInputAmount;
                this.suggestedInputAmountPrice = model.suggestedInputAmountPrice;
                this.suggestedInputAmountUnit = model.suggestedInputAmountUnit;
                this.suggestedPrice = model.suggestedPrice;
                this.suggestedSize = model.suggestedSize;
                this.suggestedUnit = model.suggestedUnit;
                this.type = model.type;
                this.unit = model.unit;
            } 

            /**
             * <p>The difference in access cost caused by the plan change. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder costInputAmountPrice(Double costInputAmountPrice) {
                this.costInputAmountPrice = costInputAmountPrice;
                return this;
            }

            /**
             * <p>The amount of accessed data in the current plan. The unit is specified by inputAmountUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder inputAmount(Double inputAmount) {
                this.inputAmount = inputAmount;
                return this;
            }

            /**
             * <p>The current access cost. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder inputAmountPrice(Double inputAmountPrice) {
                this.inputAmountPrice = inputAmountPrice;
                return this;
            }

            /**
             * <p>The unit of the current accessed data amount.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder inputAmountUnit(String inputAmountUnit) {
                this.inputAmountUnit = inputAmountUnit;
                return this;
            }

            /**
             * <p>The current storage cost. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder price(Double price) {
                this.price = price;
                return this;
            }

            /**
             * <p>The currency of the cost. RMB indicates RMB. DOLLAR indicates USD.</p>
             * 
             * <strong>example:</strong>
             * <p>RMB</p>
             */
            public Builder priceUnit(String priceUnit) {
                this.priceUnit = priceUnit;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project to which the summary belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The estimated storage cost saved after the suggestion is applied. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>35</p>
             */
            public Builder savedPrice(Double savedPrice) {
                this.savedPrice = savedPrice;
                return this;
            }

            /**
             * <p>The current storage capacity. The unit is specified by unit.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder size(Double size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The estimated amount of accessed data attributed to this storage type under the suggested plan. The unit is specified by suggestedInputAmountUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder suggestedInputAmount(Double suggestedInputAmount) {
                this.suggestedInputAmount = suggestedInputAmount;
                return this;
            }

            /**
             * <p>The estimated access cost under the suggested plan. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder suggestedInputAmountPrice(Double suggestedInputAmountPrice) {
                this.suggestedInputAmountPrice = suggestedInputAmountPrice;
                return this;
            }

            /**
             * <p>The unit of the estimated accessed data amount.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder suggestedInputAmountUnit(String suggestedInputAmountUnit) {
                this.suggestedInputAmountUnit = suggestedInputAmountUnit;
                return this;
            }

            /**
             * <p>The estimated storage cost after the suggested plan is applied. The currency is specified by priceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>65</p>
             */
            public Builder suggestedPrice(Double suggestedPrice) {
                this.suggestedPrice = suggestedPrice;
                return this;
            }

            /**
             * <p>The estimated storage capacity of this storage type after the suggestion is implemented. The unit is specified by suggestedUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>75</p>
             */
            public Builder suggestedSize(Double suggestedSize) {
                this.suggestedSize = suggestedSize;
                return this;
            }

            /**
             * <p>The unit of the estimated storage capacity after the plan is implemented.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder suggestedUnit(String suggestedUnit) {
                this.suggestedUnit = suggestedUnit;
                return this;
            }

            /**
             * <p>The summary dimension. standardStorage, lowFreqStorage, and longTermStorage indicate standard, infrequent access, and long-term storage respectively. totalStorage indicates the total.</p>
             * 
             * <strong>example:</strong>
             * <p>standardStorage</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The unit of the current storage capacity.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public StorageCostInfoList build() {
                return new StorageCostInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetStorageSuggestionEstimateSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>GetStorageSuggestionEstimateSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("storageCostInfoList")
        private java.util.List<StorageCostInfoList> storageCostInfoList;

        private Data(Builder builder) {
            this.comment = builder.comment;
            this.date = builder.date;
            this.storageCostInfoList = builder.storageCostInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return storageCostInfoList
         */
        public java.util.List<StorageCostInfoList> getStorageCostInfoList() {
            return this.storageCostInfoList;
        }

        public static final class Builder {
            private String comment; 
            private String date; 
            private java.util.List<StorageCostInfoList> storageCostInfoList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.comment = model.comment;
                this.date = model.date;
                this.storageCostInfoList = model.storageCostInfoList;
            } 

            /**
             * <p>The prompt returned when the estimation is incomplete. You can perform a parameter query later with the original parameters after receiving this prompt.</p>
             * 
             * <strong>example:</strong>
             * <p>Storage cost estimation in progress</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The date to which the estimation result belongs, in the yyyyMMdd format.</p>
             * 
             * <strong>example:</strong>
             * <p>20260102</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>The estimation results summarized by storage type and overall total.</p>
             */
            public Builder storageCostInfoList(java.util.List<StorageCostInfoList> storageCostInfoList) {
                this.storageCostInfoList = storageCostInfoList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
