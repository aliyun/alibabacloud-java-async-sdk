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
 * {@link UpdateProjectSecurityRequest} extends {@link RequestModel}
 *
 * <p>UpdateProjectSecurityRequest</p>
 */
public class UpdateProjectSecurityRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    private UpdateProjectSecurityRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateProjectSecurityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateProjectSecurityRequest, Builder> {
        private String projectName; 
        private String body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateProjectSecurityRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.body = request.body;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The request body parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;usingAcl&quot;:true,
         *   &quot;usingPolicy&quot;:true,
         *   &quot;objectCreatorHasAccessPermission&quot;:true,
         *   &quot;objectCreatorHasGrantPermission&quot;:true,
         *   &quot;labelSecurity&quot;:true,
         *   &quot;enableDownloadPrivilege&quot;:true,
         *   &quot;projectProtection&quot;:
         *   {
         *   &quot;protected&quot;: true/false
         *   &quot;exceptionPolicy&quot;:&quot;&quot;
         *   },</p>
         * <p>}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public UpdateProjectSecurityRequest build() {
            return new UpdateProjectSecurityRequest(this);
        } 

    } 

}
