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
 * {@link GetCnameTokenRequest} extends {@link RequestModel}
 *
 * <p>GetCnameTokenRequest</p>
 */
public class GetCnameTokenRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("cname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cname;

    private GetCnameTokenRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.cname = builder.cname;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCnameTokenRequest create() {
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
     * @return cname
     */
    public String getCname() {
        return this.cname;
    }

    public static final class Builder extends Request.Builder<GetCnameTokenRequest, Builder> {
        private String project; 
        private String cname; 

        private Builder() {
            super();
        } 

        private Builder(GetCnameTokenRequest request) {
            super(request);
            this.project = request.project;
            this.cname = request.cname;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The custom domain name for which you want to query the verification token. Only standard lowercase ASCII domain names are supported. Uppercase letters and trailing periods (<code>.</code>) are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>logs.example.com</p>
         */
        public Builder cname(String cname) {
            this.putQueryParameter("cname", cname);
            this.cname = cname;
            return this;
        }

        @Override
        public GetCnameTokenRequest build() {
            return new GetCnameTokenRequest(this);
        } 

    } 

}
