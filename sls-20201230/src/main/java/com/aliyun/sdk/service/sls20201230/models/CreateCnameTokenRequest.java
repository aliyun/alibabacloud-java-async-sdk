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
 * {@link CreateCnameTokenRequest} extends {@link RequestModel}
 *
 * <p>CreateCnameTokenRequest</p>
 */
public class CreateCnameTokenRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("cname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cname;

    private CreateCnameTokenRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.cname = builder.cname;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCnameTokenRequest create() {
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

    public static final class Builder extends Request.Builder<CreateCnameTokenRequest, Builder> {
        private String project; 
        private String cname; 

        private Builder() {
            super();
        } 

        private Builder(CreateCnameTokenRequest request) {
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
         * <p>The custom domain name for which ownership is to be verified.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>logs.example.com</p>
         */
        public Builder cname(String cname) {
            this.putBodyParameter("cname", cname);
            this.cname = cname;
            return this;
        }

        @Override
        public CreateCnameTokenRequest build() {
            return new CreateCnameTokenRequest(this);
        } 

    } 

}
