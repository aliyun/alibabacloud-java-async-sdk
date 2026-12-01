// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link DescribeUsersWithPermissionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeUsersWithPermissionsRequest</p>
 */
public class DescribeUsersWithPermissionsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String userType;

    private DescribeUsersWithPermissionsRequest(Builder builder) {
        super(builder);
        this.userType = builder.userType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUsersWithPermissionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return userType
     */
    public String getUserType() {
        return this.userType;
    }

    public static final class Builder extends Request.Builder<DescribeUsersWithPermissionsRequest, Builder> {
        private String userType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeUsersWithPermissionsRequest request) {
            super(request);
            this.userType = request.userType;
        } 

        /**
         * <p>Specifies whether to list the IDs of RAM users or RAM roles. Valid values:</p>
         * <ul>
         * <li><p><code>SubUser</code>: Lists the IDs of RAM users.</p>
         * </li>
         * <li><p><code>RamRole</code>: Lists the IDs of RAM roles.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        public Builder userType(String userType) {
            this.putBodyParameter("UserType", userType);
            this.userType = userType;
            return this;
        }

        @Override
        public DescribeUsersWithPermissionsRequest build() {
            return new DescribeUsersWithPermissionsRequest(this);
        } 

    } 

}
