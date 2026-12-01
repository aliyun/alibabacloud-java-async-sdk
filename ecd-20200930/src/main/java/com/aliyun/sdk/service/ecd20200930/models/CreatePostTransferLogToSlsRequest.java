// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link CreatePostTransferLogToSlsRequest} extends {@link RequestModel}
 *
 * <p>CreatePostTransferLogToSlsRequest</p>
 */
public class CreatePostTransferLogToSlsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExistedProjectName")
    private String existedProjectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlsRegionId")
    private String slsRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ttl")
    private Integer ttl;

    private CreatePostTransferLogToSlsRequest(Builder builder) {
        super(builder);
        this.existedProjectName = builder.existedProjectName;
        this.projectName = builder.projectName;
        this.slsRegionId = builder.slsRegionId;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePostTransferLogToSlsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return existedProjectName
     */
    public String getExistedProjectName() {
        return this.existedProjectName;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return slsRegionId
     */
    public String getSlsRegionId() {
        return this.slsRegionId;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder extends Request.Builder<CreatePostTransferLogToSlsRequest, Builder> {
        private String existedProjectName; 
        private String projectName; 
        private String slsRegionId; 
        private Integer ttl; 

        private Builder() {
            super();
        } 

        private Builder(CreatePostTransferLogToSlsRequest request) {
            super(request);
            this.existedProjectName = request.existedProjectName;
            this.projectName = request.projectName;
            this.slsRegionId = request.slsRegionId;
            this.ttl = request.ttl;
        } 

        /**
         * ExistedProjectName.
         */
        public Builder existedProjectName(String existedProjectName) {
            this.putQueryParameter("ExistedProjectName", existedProjectName);
            this.existedProjectName = existedProjectName;
            return this;
        }

        /**
         * ProjectName.
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("ProjectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * SlsRegionId.
         */
        public Builder slsRegionId(String slsRegionId) {
            this.putQueryParameter("SlsRegionId", slsRegionId);
            this.slsRegionId = slsRegionId;
            return this;
        }

        /**
         * Ttl.
         */
        public Builder ttl(Integer ttl) {
            this.putQueryParameter("Ttl", ttl);
            this.ttl = ttl;
            return this;
        }

        @Override
        public CreatePostTransferLogToSlsRequest build() {
            return new CreatePostTransferLogToSlsRequest(this);
        } 

    } 

}
