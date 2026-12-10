// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeAvailableModelsRequest} extends {@link RequestModel}
 *
 * <p>DescribeAvailableModelsRequest</p>
 */
public class DescribeAvailableModelsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeployForm")
    private String deployForm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KubeType")
    private String kubeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PricingOnly")
    private Boolean pricingOnly;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TuneArch")
    private String tuneArch;

    private DescribeAvailableModelsRequest(Builder builder) {
        super(builder);
        this.deployForm = builder.deployForm;
        this.kubeType = builder.kubeType;
        this.modelName = builder.modelName;
        this.modelType = builder.modelType;
        this.pricingOnly = builder.pricingOnly;
        this.regionId = builder.regionId;
        this.tuneArch = builder.tuneArch;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAvailableModelsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deployForm
     */
    public String getDeployForm() {
        return this.deployForm;
    }

    /**
     * @return kubeType
     */
    public String getKubeType() {
        return this.kubeType;
    }

    /**
     * @return modelName
     */
    public String getModelName() {
        return this.modelName;
    }

    /**
     * @return modelType
     */
    public String getModelType() {
        return this.modelType;
    }

    /**
     * @return pricingOnly
     */
    public Boolean getPricingOnly() {
        return this.pricingOnly;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tuneArch
     */
    public String getTuneArch() {
        return this.tuneArch;
    }

    public static final class Builder extends Request.Builder<DescribeAvailableModelsRequest, Builder> {
        private String deployForm; 
        private String kubeType; 
        private String modelName; 
        private String modelType; 
        private Boolean pricingOnly; 
        private String regionId; 
        private String tuneArch; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAvailableModelsRequest request) {
            super(request);
            this.deployForm = request.deployForm;
            this.kubeType = request.kubeType;
            this.modelName = request.modelName;
            this.modelType = request.modelType;
            this.pricingOnly = request.pricingOnly;
            this.regionId = request.regionId;
            this.tuneArch = request.tuneArch;
        } 

        /**
         * <p>The deployment form used for filtering. Valid values: shared and dedicated. This parameter is independent of the ModelType asset type.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder deployForm(String deployForm) {
            this.putQueryParameter("DeployForm", deployForm);
            this.deployForm = deployForm;
            return this;
        }

        /**
         * <p>The Kubernetes cluster type, such as aideploy.</p>
         * 
         * <strong>example:</strong>
         * <p>aideploy</p>
         */
        public Builder kubeType(String kubeType) {
            this.putQueryParameter("KubeType", kubeType);
            this.kubeType = kubeType;
            return this;
        }

        /**
         * <p>The model name for exact matching. For custom models, you can also query by the registered asset name CustomModelName.</p>
         * 
         * <strong>example:</strong>
         * <p>my-qwen3</p>
         */
        public Builder modelName(String modelName) {
            this.putQueryParameter("ModelName", modelName);
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model type. Valid values: custom and public. If this parameter is not specified, all models are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder modelType(String modelType) {
            this.putQueryParameter("ModelType", modelType);
            this.modelType = modelType;
            return this;
        }

        /**
         * <p>Specifies whether to query only the pricing catalog. If this parameter is set to true, ModelName must be specified, and ModelType must be set to public or custom. If this parameter is explicitly set to false, the value is passed through as is. If this parameter is omitted, no default value is injected.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder pricingOnly(Boolean pricingOnly) {
            this.putQueryParameter("PricingOnly", pricingOnly);
            this.pricingOnly = pricingOnly;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The model fine-tuning architecture. If this parameter is omitted, the platform uses the default value.</p>
         * 
         * <strong>example:</strong>
         * <p>swift</p>
         */
        public Builder tuneArch(String tuneArch) {
            this.putQueryParameter("TuneArch", tuneArch);
            this.tuneArch = tuneArch;
            return this;
        }

        @Override
        public DescribeAvailableModelsRequest build() {
            return new DescribeAvailableModelsRequest(this);
        } 

    } 

}
