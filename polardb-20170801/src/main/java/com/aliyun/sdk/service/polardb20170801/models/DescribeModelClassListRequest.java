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
 * {@link DescribeModelClassListRequest} extends {@link RequestModel}
 *
 * <p>DescribeModelClassListRequest</p>
 */
public class DescribeModelClassListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClassCode")
    private String classCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedDBType")
    private String relatedDBType;

    private DescribeModelClassListRequest(Builder builder) {
        super(builder);
        this.classCode = builder.classCode;
        this.modelName = builder.modelName;
        this.modelType = builder.modelType;
        this.regionId = builder.regionId;
        this.relatedDBType = builder.relatedDBType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeModelClassListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return classCode
     */
    public String getClassCode() {
        return this.classCode;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return relatedDBType
     */
    public String getRelatedDBType() {
        return this.relatedDBType;
    }

    public static final class Builder extends Request.Builder<DescribeModelClassListRequest, Builder> {
        private String classCode; 
        private String modelName; 
        private String modelType; 
        private String regionId; 
        private String relatedDBType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeModelClassListRequest request) {
            super(request);
            this.classCode = request.classCode;
            this.modelName = request.modelName;
            this.modelType = request.modelType;
            this.regionId = request.regionId;
            this.relatedDBType = request.relatedDBType;
        } 

        /**
         * <p>The specification code used for exact filtering. The filtered results represent the intersection of the associated database family and the model support scope.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.ai.g8.2xlarge</p>
         */
        public Builder classCode(String classCode) {
            this.putQueryParameter("ClassCode", classCode);
            this.classCode = classCode;
            return this;
        }

        /**
         * <p>The name of the model asset. For public models, use the platform model name. For custom models, use CustomModelName.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        public Builder modelName(String modelName) {
            this.putQueryParameter("ModelName", modelName);
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The model type. Valid values: public and custom. If this parameter is not empty, ModelName must also be provided.</p>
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
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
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
         * <p>The associated database type. Valid values: mysql and pg. If this parameter is not provided or is left empty, the default value is pg. This parameter is independent of the inference engine.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        public Builder relatedDBType(String relatedDBType) {
            this.putQueryParameter("RelatedDBType", relatedDBType);
            this.relatedDBType = relatedDBType;
            return this;
        }

        @Override
        public DescribeModelClassListRequest build() {
            return new DescribeModelClassListRequest(this);
        } 

    } 

}
