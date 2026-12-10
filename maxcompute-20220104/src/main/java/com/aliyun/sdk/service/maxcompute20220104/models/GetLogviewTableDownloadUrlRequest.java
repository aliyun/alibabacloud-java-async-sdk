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
 * {@link GetLogviewTableDownloadUrlRequest} extends {@link RequestModel}
 *
 * <p>GetLogviewTableDownloadUrlRequest</p>
 */
public class GetLogviewTableDownloadUrlRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instance")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instance;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("extendParams")
    private String extendParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("useVpcEndpoint")
    private Boolean useVpcEndpoint;

    private GetLogviewTableDownloadUrlRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.instance = builder.instance;
        this.extendParams = builder.extendParams;
        this.useVpcEndpoint = builder.useVpcEndpoint;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLogviewTableDownloadUrlRequest create() {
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
     * @return instance
     */
    public String getInstance() {
        return this.instance;
    }

    /**
     * @return extendParams
     */
    public String getExtendParams() {
        return this.extendParams;
    }

    /**
     * @return useVpcEndpoint
     */
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

    public static final class Builder extends Request.Builder<GetLogviewTableDownloadUrlRequest, Builder> {
        private String project; 
        private String instance; 
        private String extendParams; 
        private Boolean useVpcEndpoint; 

        private Builder() {
            super();
        } 

        private Builder(GetLogviewTableDownloadUrlRequest request) {
            super(request);
            this.project = request.project;
            this.instance = request.instance;
            this.extendParams = request.extendParams;
            this.useVpcEndpoint = request.useVpcEndpoint;
        } 

        /**
         * <p>The name of the MaxCompute project to which the job instance belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The ID of the job instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20250101000000000g0000000001</p>
         */
        public Builder instance(String instance) {
            this.putPathParameter("instance", instance);
            this.instance = instance;
            return this;
        }

        /**
         * <p>The JSON string of extended parameters. Both keys and values are strings. You can use the version key to specify the version of the LogView table data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:&quot;detail&quot;}</p>
         */
        public Builder extendParams(String extendParams) {
            this.putQueryParameter("extendParams", extendParams);
            this.extendParams = extendParams;
            return this;
        }

        /**
         * <p>Specifies whether to generate a VPC download URL. A value of true indicates that a VPC endpoint is used. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder useVpcEndpoint(Boolean useVpcEndpoint) {
            this.putQueryParameter("useVpcEndpoint", useVpcEndpoint);
            this.useVpcEndpoint = useVpcEndpoint;
            return this;
        }

        @Override
        public GetLogviewTableDownloadUrlRequest build() {
            return new GetLogviewTableDownloadUrlRequest(this);
        } 

    } 

}
