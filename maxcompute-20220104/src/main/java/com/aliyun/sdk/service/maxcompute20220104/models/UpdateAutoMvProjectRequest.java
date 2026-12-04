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
 * {@link UpdateAutoMvProjectRequest} extends {@link RequestModel}
 *
 * <p>UpdateAutoMvProjectRequest</p>
 */
public class UpdateAutoMvProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("enable")
    private Boolean enable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("storageSize")
    private Long storageSize;

    private UpdateAutoMvProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.enable = builder.enable;
        this.storageSize = builder.storageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAutoMvProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return storageSize
     */
    public Long getStorageSize() {
        return this.storageSize;
    }

    public static final class Builder extends Request.Builder<UpdateAutoMvProjectRequest, Builder> {
        private String project; 
        private Boolean enable; 
        private Long storageSize; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAutoMvProjectRequest request) {
            super(request);
            this.project = request.project;
            this.enable = request.enable;
            this.storageSize = request.storageSize;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic materialized views. Default value: false, which indicates that automatic materialized views are disabled.</p>
         */
        public Builder enable(Boolean enable) {
            this.putQueryParameter("enable", enable);
            this.enable = enable;
            return this;
        }

        /**
         * <p>The storage quota for automatic materialized views, in GB. If this parameter is omitted or set to -1, the existing quota is not adjusted.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder storageSize(Long storageSize) {
            this.putQueryParameter("storageSize", storageSize);
            this.storageSize = storageSize;
            return this;
        }

        @Override
        public UpdateAutoMvProjectRequest build() {
            return new UpdateAutoMvProjectRequest(this);
        } 

    } 

}
