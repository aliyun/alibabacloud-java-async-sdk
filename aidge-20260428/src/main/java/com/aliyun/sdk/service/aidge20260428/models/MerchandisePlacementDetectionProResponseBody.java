// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aidge20260428.models;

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
 * {@link MerchandisePlacementDetectionProResponseBody} extends {@link TeaModel}
 *
 * <p>MerchandisePlacementDetectionProResponseBody</p>
 */
public class MerchandisePlacementDetectionProResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private MerchandisePlacementDetectionProResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MerchandisePlacementDetectionProResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(MerchandisePlacementDetectionProResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The detection results of the Pro edition.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The return message or failure description.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>70CBEFDF-BB17-1EB3-8A21-569F3124738F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public MerchandisePlacementDetectionProResponseBody build() {
            return new MerchandisePlacementDetectionProResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link MerchandisePlacementDetectionProResponseBody} extends {@link TeaModel}
     *
     * <p>MerchandisePlacementDetectionProResponseBody</p>
     */
    public static class Top1 extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Score")
        private Double score;

        @com.aliyun.core.annotation.NameInMap("SkuId")
        private String skuId;

        @com.aliyun.core.annotation.NameInMap("SkuName")
        private String skuName;

        private Top1(Builder builder) {
            this.score = builder.score;
            this.skuId = builder.skuId;
            this.skuName = builder.skuName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Top1 create() {
            return builder().build();
        }

        /**
         * @return score
         */
        public Double getScore() {
            return this.score;
        }

        /**
         * @return skuId
         */
        public String getSkuId() {
            return this.skuId;
        }

        /**
         * @return skuName
         */
        public String getSkuName() {
            return this.skuName;
        }

        public static final class Builder {
            private Double score; 
            private String skuId; 
            private String skuName; 

            private Builder() {
            } 

            private Builder(Top1 model) {
                this.score = model.score;
                this.skuId = model.skuId;
                this.skuName = model.skuName;
            } 

            /**
             * Score.
             */
            public Builder score(Double score) {
                this.score = score;
                return this;
            }

            /**
             * SkuId.
             */
            public Builder skuId(String skuId) {
                this.skuId = skuId;
                return this;
            }

            /**
             * SkuName.
             */
            public Builder skuName(String skuName) {
                this.skuName = skuName;
                return this;
            }

            public Top1 build() {
                return new Top1(this);
            } 

        } 

    }
    /**
     * 
     * {@link MerchandisePlacementDetectionProResponseBody} extends {@link TeaModel}
     *
     * <p>MerchandisePlacementDetectionProResponseBody</p>
     */
    public static class Topk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Rank")
        private Integer rank;

        @com.aliyun.core.annotation.NameInMap("Score")
        private Double score;

        @com.aliyun.core.annotation.NameInMap("SkuId")
        private String skuId;

        @com.aliyun.core.annotation.NameInMap("SkuName")
        private String skuName;

        private Topk(Builder builder) {
            this.rank = builder.rank;
            this.score = builder.score;
            this.skuId = builder.skuId;
            this.skuName = builder.skuName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Topk create() {
            return builder().build();
        }

        /**
         * @return rank
         */
        public Integer getRank() {
            return this.rank;
        }

        /**
         * @return score
         */
        public Double getScore() {
            return this.score;
        }

        /**
         * @return skuId
         */
        public String getSkuId() {
            return this.skuId;
        }

        /**
         * @return skuName
         */
        public String getSkuName() {
            return this.skuName;
        }

        public static final class Builder {
            private Integer rank; 
            private Double score; 
            private String skuId; 
            private String skuName; 

            private Builder() {
            } 

            private Builder(Topk model) {
                this.rank = model.rank;
                this.score = model.score;
                this.skuId = model.skuId;
                this.skuName = model.skuName;
            } 

            /**
             * Rank.
             */
            public Builder rank(Integer rank) {
                this.rank = rank;
                return this;
            }

            /**
             * Score.
             */
            public Builder score(Double score) {
                this.score = score;
                return this;
            }

            /**
             * SkuId.
             */
            public Builder skuId(String skuId) {
                this.skuId = skuId;
                return this;
            }

            /**
             * SkuName.
             */
            public Builder skuName(String skuName) {
                this.skuName = skuName;
                return this;
            }

            public Topk build() {
                return new Topk(this);
            } 

        } 

    }
    /**
     * 
     * {@link MerchandisePlacementDetectionProResponseBody} extends {@link TeaModel}
     *
     * <p>MerchandisePlacementDetectionProResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bbox")
        private java.util.List<Double> bbox;

        @com.aliyun.core.annotation.NameInMap("Idx")
        private Integer idx;

        @com.aliyun.core.annotation.NameInMap("Top1")
        private Top1 top1;

        @com.aliyun.core.annotation.NameInMap("Topk")
        private java.util.List<Topk> topk;

        private DataData(Builder builder) {
            this.bbox = builder.bbox;
            this.idx = builder.idx;
            this.top1 = builder.top1;
            this.topk = builder.topk;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return bbox
         */
        public java.util.List<Double> getBbox() {
            return this.bbox;
        }

        /**
         * @return idx
         */
        public Integer getIdx() {
            return this.idx;
        }

        /**
         * @return top1
         */
        public Top1 getTop1() {
            return this.top1;
        }

        /**
         * @return topk
         */
        public java.util.List<Topk> getTopk() {
            return this.topk;
        }

        public static final class Builder {
            private java.util.List<Double> bbox; 
            private Integer idx; 
            private Top1 top1; 
            private java.util.List<Topk> topk; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.bbox = model.bbox;
                this.idx = model.idx;
                this.top1 = model.top1;
                this.topk = model.topk;
            } 

            /**
             * Bbox.
             */
            public Builder bbox(java.util.List<Double> bbox) {
                this.bbox = bbox;
                return this;
            }

            /**
             * <p>The index of the bounding box, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder idx(Integer idx) {
                this.idx = idx;
                return this;
            }

            /**
             * Top1.
             */
            public Builder top1(Top1 top1) {
                this.top1 = top1;
                return this;
            }

            /**
             * Topk.
             */
            public Builder topk(java.util.List<Topk> topk) {
                this.topk = topk;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link MerchandisePlacementDetectionProResponseBody} extends {@link TeaModel}
     *
     * <p>MerchandisePlacementDetectionProResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BoxCount")
        private Integer boxCount;

        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("UsageMap")
        private java.util.Map<String, Long> usageMap;

        private Data(Builder builder) {
            this.boxCount = builder.boxCount;
            this.data = builder.data;
            this.usageMap = builder.usageMap;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return boxCount
         */
        public Integer getBoxCount() {
            return this.boxCount;
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return usageMap
         */
        public java.util.Map<String, Long> getUsageMap() {
            return this.usageMap;
        }

        public static final class Builder {
            private Integer boxCount; 
            private java.util.List<DataData> data; 
            private java.util.Map<String, Long> usageMap; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.boxCount = model.boxCount;
                this.data = model.data;
                this.usageMap = model.usageMap;
            } 

            /**
             * <p>The number of valid bounding boxes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder boxCount(Integer boxCount) {
                this.boxCount = boxCount;
                return this;
            }

            /**
             * <p>The list of detection details for each bounding box.</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The usage information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ProcessingCount&quot;:1}</p>
             */
            public Builder usageMap(java.util.Map<String, Long> usageMap) {
                this.usageMap = usageMap;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
