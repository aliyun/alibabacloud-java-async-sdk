// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeImageCriteriaRequest} extends {@link RequestModel}
 *
 * <p>DescribeImageCriteriaRequest</p>
 */
public class DescribeImageCriteriaRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CriteriaScene")
    private String criteriaScene;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Value")
    private String value;

    private DescribeImageCriteriaRequest(Builder builder) {
        super(builder);
        this.criteriaScene = builder.criteriaScene;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeImageCriteriaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return criteriaScene
     */
    public String getCriteriaScene() {
        return this.criteriaScene;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    public static final class Builder extends Request.Builder<DescribeImageCriteriaRequest, Builder> {
        private String criteriaScene; 
        private Long resourceDirectoryAccountId; 
        private String value; 

        private Builder() {
            super();
        } 

        private Builder(DescribeImageCriteriaRequest request) {
            super(request);
            this.criteriaScene = request.criteriaScene;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.value = request.value;
        } 

        /**
         * <p>The filter scenario. When set to IMAGE_ASSET, returns the risk level and repository namespace filter options for the image asset list.</p>
         * 
         * <strong>example:</strong>
         * <p>IMAGE_ASSET</p>
         */
        public Builder criteriaScene(String criteriaScene) {
            this.putQueryParameter("CriteriaScene", criteriaScene);
            this.criteriaScene = criteriaScene;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The fuzzy match value entered when querying images.</p>
         * <blockquote>
         * <p>This parameter supports fuzzy queries for image IDs, image tags, image instance IDs, image repository names, image repository IDs, image repository namespaces, image regions, image digests, and image repository types.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>525</p>
         */
        public Builder value(String value) {
            this.putQueryParameter("Value", value);
            this.value = value;
            return this;
        }

        @Override
        public DescribeImageCriteriaRequest build() {
            return new DescribeImageCriteriaRequest(this);
        } 

    } 

}
