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
 * {@link CheckRamRoleRequest} extends {@link RequestModel}
 *
 * <p>CheckRamRoleRequest</p>
 */
public class CheckRamRoleRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("roleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("check")
    private String check;

    private CheckRamRoleRequest(Builder builder) {
        super(builder);
        this.roleName = builder.roleName;
        this.check = builder.check;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckRamRoleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return roleName
     */
    public String getRoleName() {
        return this.roleName;
    }

    /**
     * @return check
     */
    public String getCheck() {
        return this.check;
    }

    public static final class Builder extends Request.Builder<CheckRamRoleRequest, Builder> {
        private String roleName; 
        private String check; 

        private Builder() {
            super();
        } 

        private Builder(CheckRamRoleRequest request) {
            super(request);
            this.roleName = request.roleName;
            this.check = request.check;
        } 

        /**
         * <p>The name of the RAM role to check.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_role</p>
         */
        public Builder roleName(String roleName) {
            this.putPathParameter("roleName", roleName);
            this.roleName = roleName;
            return this;
        }

        /**
         * <p>The check mode flag. Pass this query parameter to select the role check operation.</p>
         * 
         * <strong>example:</strong>
         * <p>NoUse</p>
         */
        public Builder check(String check) {
            this.putQueryParameter("check", check);
            this.check = check;
            return this;
        }

        @Override
        public CheckRamRoleRequest build() {
            return new CheckRamRoleRequest(this);
        } 

    } 

}
