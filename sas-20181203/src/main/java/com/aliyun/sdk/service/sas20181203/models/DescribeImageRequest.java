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
 * {@link DescribeImageRequest} extends {@link RequestModel}
 *
 * <p>DescribeImageRequest</p>
 */
public class DescribeImageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageRepoId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageRepoId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageTag")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private DescribeImageRequest(Builder builder) {
        super(builder);
        this.imageInstanceId = builder.imageInstanceId;
        this.imageRegionId = builder.imageRegionId;
        this.imageRepoId = builder.imageRepoId;
        this.imageTag = builder.imageTag;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeImageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageInstanceId
     */
    public String getImageInstanceId() {
        return this.imageInstanceId;
    }

    /**
     * @return imageRegionId
     */
    public String getImageRegionId() {
        return this.imageRegionId;
    }

    /**
     * @return imageRepoId
     */
    public String getImageRepoId() {
        return this.imageRepoId;
    }

    /**
     * @return imageTag
     */
    public String getImageTag() {
        return this.imageTag;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<DescribeImageRequest, Builder> {
        private String imageInstanceId; 
        private String imageRegionId; 
        private String imageRepoId; 
        private String imageTag; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeImageRequest request) {
            super(request);
            this.imageInstanceId = request.imageInstanceId;
            this.imageRegionId = request.imageRegionId;
            this.imageRepoId = request.imageRepoId;
            this.imageTag = request.imageTag;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The ID of the Container Registry Enterprise Edition instance. The ID is in the cri-xxx format.</p>
         * <blockquote>
         * <p>You can obtain the instance ID by calling the ListInstance operation of Container Registry. The SAS asset ID returned by DescribeImageInstances is not applicable to this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-hfs6gaawhyu6****</p>
         */
        public Builder imageInstanceId(String imageInstanceId) {
            this.putQueryParameter("ImageInstanceId", imageInstanceId);
            this.imageInstanceId = imageInstanceId;
            return this;
        }

        /**
         * <p>The region ID of the Container Registry Enterprise Enterprise instance.</p>
         * <blockquote>
         * <p>The region ID must be the same as the region where the Enterprise Enterprise instance specified by ImageInstanceId is deployed, such as cn-hangzhou.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder imageRegionId(String imageRegionId) {
            this.putQueryParameter("ImageRegionId", imageRegionId);
            this.imageRegionId = imageRegionId;
            return this;
        }

        /**
         * <p>The ID of the Container Registry Enterprise Edition repository. The ID is in the crr-xxx format.</p>
         * <blockquote>
         * <p>You can obtain the repository ID by calling the ListRepository operation of Container Registry. The repository ID returned by DescribeImageInstances is not applicable to this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>crr-7i88t7lx3fmf****</p>
         */
        public Builder imageRepoId(String imageRepoId) {
            this.putQueryParameter("ImageRepoId", imageRepoId);
            this.imageRepoId = imageRepoId;
            return this;
        }

        /**
         * <p>The tag of the image in the Container Registry Enterprise Edition repository.</p>
         * <blockquote>
         * <p>You can obtain the image tag by calling the ListRepoTag operation of Container Registry. The server verifies that the tag exists in the specified repository.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1.8.0.15</p>
         */
        public Builder imageTag(String imageTag) {
            this.putQueryParameter("ImageTag", imageTag);
            this.imageTag = imageTag;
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

        @Override
        public DescribeImageRequest build() {
            return new DescribeImageRequest(this);
        } 

    } 

}
