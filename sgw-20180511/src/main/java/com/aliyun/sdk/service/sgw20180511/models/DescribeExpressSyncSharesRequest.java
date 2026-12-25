// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeExpressSyncSharesRequest} extends {@link RequestModel}
 *
 * <p>DescribeExpressSyncSharesRequest</p>
 */
public class DescribeExpressSyncSharesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpressSyncIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expressSyncIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsExternal")
    private Boolean isExternal;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private DescribeExpressSyncSharesRequest(Builder builder) {
        super(builder);
        this.expressSyncIds = builder.expressSyncIds;
        this.isExternal = builder.isExternal;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeExpressSyncSharesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expressSyncIds
     */
    public String getExpressSyncIds() {
        return this.expressSyncIds;
    }

    /**
     * @return isExternal
     */
    public Boolean getIsExternal() {
        return this.isExternal;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<DescribeExpressSyncSharesRequest, Builder> {
        private String expressSyncIds; 
        private Boolean isExternal; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(DescribeExpressSyncSharesRequest request) {
            super(request);
            this.expressSyncIds = request.expressSyncIds;
            this.isExternal = request.isExternal;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>A list of express synchronization group IDs. The IDs are separated by commas.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sync-0002xetjdlxne2sd***,sync-0004agfrbke1l39p***</p>
         */
        public Builder expressSyncIds(String expressSyncIds) {
            this.putQueryParameter("ExpressSyncIds", expressSyncIds);
            this.expressSyncIds = expressSyncIds;
            return this;
        }

        /**
         * <p>Specifies whether to query the shares that have been added to the express synchronization group. Valid values:</p>
         * <ul>
         * <li>true: queries the information about shares that can be added to the express synchronization group.</li>
         * <li>false: queries the information about shares that are in the express synchronization group.</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isExternal(Boolean isExternal) {
            this.putQueryParameter("IsExternal", isExternal);
            this.isExternal = isExternal;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        @Override
        public DescribeExpressSyncSharesRequest build() {
            return new DescribeExpressSyncSharesRequest(this);
        } 

    } 

}
