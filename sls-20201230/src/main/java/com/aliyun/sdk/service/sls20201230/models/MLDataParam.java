// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link MLDataParam} extends {@link TeaModel}
 *
 * <p>MLDataParam</p>
 */
public class MLDataParam extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("annotationdataId")
    private String annotationdataId;

    @com.aliyun.core.annotation.NameInMap("annotations")
    private java.util.Map<String, MLDataParamAnnotationsValue> annotations;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, String> config;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("dataHash")
    private String dataHash;

    @com.aliyun.core.annotation.NameInMap("datasetId")
    private String datasetId;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private Long lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("predictions")
    private java.util.Map<String, MLDataParamPredictionsValue> predictions;

    @com.aliyun.core.annotation.NameInMap("value")
    private String value;

    @com.aliyun.core.annotation.NameInMap("valueType")
    private String valueType;

    private MLDataParam(Builder builder) {
        this.annotationdataId = builder.annotationdataId;
        this.annotations = builder.annotations;
        this.config = builder.config;
        this.createTime = builder.createTime;
        this.dataHash = builder.dataHash;
        this.datasetId = builder.datasetId;
        this.lastModifyTime = builder.lastModifyTime;
        this.predictions = builder.predictions;
        this.value = builder.value;
        this.valueType = builder.valueType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MLDataParam create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return annotationdataId
     */
    public String getAnnotationdataId() {
        return this.annotationdataId;
    }

    /**
     * @return annotations
     */
    public java.util.Map<String, MLDataParamAnnotationsValue> getAnnotations() {
        return this.annotations;
    }

    /**
     * @return config
     */
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return dataHash
     */
    public String getDataHash() {
        return this.dataHash;
    }

    /**
     * @return datasetId
     */
    public String getDatasetId() {
        return this.datasetId;
    }

    /**
     * @return lastModifyTime
     */
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return predictions
     */
    public java.util.Map<String, MLDataParamPredictionsValue> getPredictions() {
        return this.predictions;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    /**
     * @return valueType
     */
    public String getValueType() {
        return this.valueType;
    }

    public static final class Builder {
        private String annotationdataId; 
        private java.util.Map<String, MLDataParamAnnotationsValue> annotations; 
        private java.util.Map<String, String> config; 
        private Long createTime; 
        private String dataHash; 
        private String datasetId; 
        private Long lastModifyTime; 
        private java.util.Map<String, MLDataParamPredictionsValue> predictions; 
        private String value; 
        private String valueType; 

        private Builder() {
        } 

        private Builder(MLDataParam model) {
            this.annotationdataId = model.annotationdataId;
            this.annotations = model.annotations;
            this.config = model.config;
            this.createTime = model.createTime;
            this.dataHash = model.dataHash;
            this.datasetId = model.datasetId;
            this.lastModifyTime = model.lastModifyTime;
            this.predictions = model.predictions;
            this.value = model.value;
            this.valueType = model.valueType;
        } 

        /**
         * <p>The unique identifier of the data.</p>
         * 
         * <strong>example:</strong>
         * <p>dc74b0f569126bb310e1ba6454c351ac</p>
         */
        public Builder annotationdataId(String annotationdataId) {
            this.annotationdataId = annotationdataId;
            return this;
        }

        /**
         * <p>The annotation information.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;annotatedBy&quot;: &quot;xxxx&quot;,
         *     &quot;updateTime&quot;: 1694761550,
         *     &quot;results&quot;: [
         *       {
         *         &quot;result&quot;: &quot;SPIKE_UP_TYPE&quot;
         *       }
         *     ]
         *   }</p>
         */
        public Builder annotations(java.util.Map<String, MLDataParamAnnotationsValue> annotations) {
            this.annotations = annotations;
            return this;
        }

        /**
         * <p>The configuration information of the data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;key&quot;: &quot;simulator-nginx-demo&quot;
         * }</p>
         */
        public Builder config(java.util.Map<String, String> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1695094335</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The hash value of the data content.</p>
         * 
         * <strong>example:</strong>
         * <p>59db060bd89468245d76416a68a510ac</p>
         */
        public Builder dataHash(String dataHash) {
            this.dataHash = dataHash;
            return this;
        }

        /**
         * <p>The ID of the associated dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>cb8cc4eb51a85e823471cdb368fae9be</p>
         */
        public Builder datasetId(String datasetId) {
            this.datasetId = datasetId;
            return this;
        }

        /**
         * <p>The last modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>1695094335</p>
         */
        public Builder lastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The model preview result information.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;annotatedBy&quot;: &quot;xxx&quot;,
         *     &quot;updateTime&quot;: 1694761550,
         *     &quot;results&quot;: [{
         *         &quot;result&quot;: &quot;SPIKE_UP_TYPE&quot;
         *     }]
         * }</p>
         */
        public Builder predictions(java.util.Map<String, MLDataParamPredictionsValue> predictions) {
            this.predictions = predictions;
            return this;
        }

        /**
         * <p>The data source.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx/xxx/xxx/</p>
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /**
         * <p>The data source format.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        public Builder valueType(String valueType) {
            this.valueType = valueType;
            return this;
        }

        public MLDataParam build() {
            return new MLDataParam(this);
        } 

    } 

}
