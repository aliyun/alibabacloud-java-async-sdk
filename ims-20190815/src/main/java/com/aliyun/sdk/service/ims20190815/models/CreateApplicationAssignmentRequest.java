// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ims20190815.models;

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
 * {@link CreateApplicationAssignmentRequest} extends {@link RequestModel}
 *
 * <p>CreateApplicationAssignmentRequest</p>
 */
public class CreateApplicationAssignmentRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrincipalName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String principalName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrincipalType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String principalType;

    private CreateApplicationAssignmentRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
        this.principalName = builder.principalName;
        this.principalType = builder.principalType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateApplicationAssignmentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return principalName
     */
    public String getPrincipalName() {
        return this.principalName;
    }

    /**
     * @return principalType
     */
    public String getPrincipalType() {
        return this.principalType;
    }

    public static final class Builder extends Request.Builder<CreateApplicationAssignmentRequest, Builder> {
        private String appId; 
        private String principalName; 
        private String principalType; 

        private Builder() {
            super();
        } 

        private Builder(CreateApplicationAssignmentRequest request) {
            super(request);
            this.appId = request.appId;
            this.principalName = request.principalName;
            this.principalType = request.principalType;
        } 

        /**
         * <p>The application ID.</p>
         * <p>Before calling this operation, the assignment type (<code>AssignmentType</code>) of the target application must be set to <code>OnDemand</code> (on-demand assignment). Valid values of the assignment type:</p>
         * <ul>
         * <li><code>AllowAll</code>: No assignment is required. All RAM users and roles are allowed to access the application.</li>
         * <li><code>OnDemand</code>: On-demand assignment. RAM users and roles can access the application only after it is assigned to them.</li>
         * </ul>
         * <p>If the current assignment type of the target application is <code>AllowAll</code>, you must first call <code>SetApplicationAssignmentType</code> to switch it to <code>OnDemand</code>, and then call this operation to assign the application to the specified principal. You can call <code>GetApplicationProvisionInfo</code> or <code>ListApplicationProvisionInfos</code> to query the current assignment type of the target application.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>472457090344041****</p>
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * <p>The principal name of the RAM user or the role name.</p>
         * <ul>
         * <li>User principal name: The format is <code>&lt;username&gt;@&lt;account-id&gt;.onaliyun.com</code>. You can obtain it by calling the <code>GetUser</code> or <code>ListUsers</code> operation.</li>
         * <li>Role name: You can obtain it by calling the RAM <code>ListRoles</code> operation.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:user@example.onaliyun.com">user@example.onaliyun.com</a></p>
         */
        public Builder principalName(String principalName) {
            this.putQueryParameter("PrincipalName", principalName);
            this.principalName = principalName;
            return this;
        }

        /**
         * <p>The type of the principal to which the application is assigned.</p>
         * <ul>
         * <li>user: The principal is a RAM user. In this case, PrincipalName must be the user principal name.</li>
         * <li>role: The principal is a RAM role. In this case, PrincipalName must be the role name.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder principalType(String principalType) {
            this.putQueryParameter("PrincipalType", principalType);
            this.principalType = principalType;
            return this;
        }

        @Override
        public CreateApplicationAssignmentRequest build() {
            return new CreateApplicationAssignmentRequest(this);
        } 

    } 

}
