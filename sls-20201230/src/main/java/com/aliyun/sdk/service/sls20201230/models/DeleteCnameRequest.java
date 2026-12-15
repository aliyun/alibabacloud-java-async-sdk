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
 * {@link DeleteCnameRequest} extends {@link RequestModel}
 *
 * <p>DeleteCnameRequest</p>
 */
public class DeleteCnameRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    private DeleteCnameRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.domain = builder.domain;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCnameRequest create() {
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
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    public static final class Builder extends Request.Builder<DeleteCnameRequest, Builder> {
        private String project; 
        private String domain; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCnameRequest request) {
            super(request);
            this.project = request.project;
            this.domain = request.domain;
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
         * <p>The custom domain name to be deleted or disassociated. Only standard lowercase ASCII domain names are supported. Uppercase letters and trailing periods (<code>.</code>) are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>logs.example.com</p>
         */
        public Builder domain(String domain) {
            this.putPathParameter("domain", domain);
            this.domain = domain;
            return this;
        }

        @Override
        public DeleteCnameRequest build() {
            return new DeleteCnameRequest(this);
        } 

    } 

}
