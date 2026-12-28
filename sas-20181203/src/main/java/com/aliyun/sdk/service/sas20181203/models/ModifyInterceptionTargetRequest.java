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
 * {@link ModifyInterceptionTargetRequest} extends {@link RequestModel}
 *
 * <p>ModifyInterceptionTargetRequest</p>
 */
public class ModifyInterceptionTargetRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageList")
    private java.util.List<String> imageList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagList")
    private java.util.List<String> tagList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long targetId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetType;

    private ModifyInterceptionTargetRequest(Builder builder) {
        super(builder);
        this.appName = builder.appName;
        this.imageList = builder.imageList;
        this.namespace = builder.namespace;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.tagList = builder.tagList;
        this.targetId = builder.targetId;
        this.targetName = builder.targetName;
        this.targetType = builder.targetType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyInterceptionTargetRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return imageList
     */
    public java.util.List<String> getImageList() {
        return this.imageList;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return tagList
     */
    public java.util.List<String> getTagList() {
        return this.tagList;
    }

    /**
     * @return targetId
     */
    public Long getTargetId() {
        return this.targetId;
    }

    /**
     * @return targetName
     */
    public String getTargetName() {
        return this.targetName;
    }

    /**
     * @return targetType
     */
    public String getTargetType() {
        return this.targetType;
    }

    public static final class Builder extends Request.Builder<ModifyInterceptionTargetRequest, Builder> {
        private String appName; 
        private java.util.List<String> imageList; 
        private String namespace; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> tagList; 
        private Long targetId; 
        private String targetName; 
        private String targetType; 

        private Builder() {
            super();
        } 

        private Builder(ModifyInterceptionTargetRequest request) {
            super(request);
            this.appName = request.appName;
            this.imageList = request.imageList;
            this.namespace = request.namespace;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.tagList = request.tagList;
            this.targetId = request.targetId;
            this.targetName = request.targetName;
            this.targetType = request.targetType;
        } 

        /**
         * <p>The application name.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeContainerTags~~">DescribeContainerTags</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>yasintt-daemonst</p>
         */
        public Builder appName(String appName) {
            this.putQueryParameter("AppName", appName);
            this.appName = appName;
            return this;
        }

        /**
         * <p>The list of images.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeContainerTags~~">DescribeContainerTags</a> operation to obtain this parameter.</p>
         * </blockquote>
         */
        public Builder imageList(java.util.List<String> imageList) {
            this.putQueryParameter("ImageList", imageList);
            this.imageList = imageList;
            return this;
        }

        /**
         * <p>The namespace.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeContainerTags~~">DescribeContainerTags</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo4</p>
         */
        public Builder namespace(String namespace) {
            this.putQueryParameter("Namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeContainerTags~~">DescribeContainerTags</a> operation to obtain this parameter.</p>
         * </blockquote>
         */
        public Builder tagList(java.util.List<String> tagList) {
            this.putQueryParameter("TagList", tagList);
            this.tagList = tagList;
            return this;
        }

        /**
         * <p>The ID of the network object.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListInterceptionTargetPage~~">ListInterceptionTargetPage</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>400913</p>
         */
        public Builder targetId(Long targetId) {
            this.putQueryParameter("TargetId", targetId);
            this.targetId = targetId;
            return this;
        }

        /**
         * <p>The name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test001</p>
         */
        public Builder targetName(String targetName) {
            this.putQueryParameter("TargetName", targetName);
            this.targetName = targetName;
            return this;
        }

        /**
         * <p>The target type. Valid values:</p>
         * <ul>
         * <li><strong>IMAGE</strong>: image</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>IMAGE</p>
         */
        public Builder targetType(String targetType) {
            this.putQueryParameter("TargetType", targetType);
            this.targetType = targetType;
            return this;
        }

        @Override
        public ModifyInterceptionTargetRequest build() {
            return new ModifyInterceptionTargetRequest(this);
        } 

    } 

}
