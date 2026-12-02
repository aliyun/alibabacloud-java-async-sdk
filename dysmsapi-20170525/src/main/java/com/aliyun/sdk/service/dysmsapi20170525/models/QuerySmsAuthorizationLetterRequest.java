// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QuerySmsAuthorizationLetterRequest} extends {@link RequestModel}
 *
 * <p>QuerySmsAuthorizationLetterRequest</p>
 */
public class QuerySmsAuthorizationLetterRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterIdList")
    private java.util.List<Long> authorizationLetterIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrganizationCode")
    private String organizationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private QuerySmsAuthorizationLetterRequest(Builder builder) {
        super(builder);
        this.authorizationLetterIdList = builder.authorizationLetterIdList;
        this.organizationCode = builder.organizationCode;
        this.ownerId = builder.ownerId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.signName = builder.signName;
        this.state = builder.state;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySmsAuthorizationLetterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authorizationLetterIdList
     */
    public java.util.List<Long> getAuthorizationLetterIdList() {
        return this.authorizationLetterIdList;
    }

    /**
     * @return organizationCode
     */
    public String getOrganizationCode() {
        return this.organizationCode;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<QuerySmsAuthorizationLetterRequest, Builder> {
        private java.util.List<Long> authorizationLetterIdList; 
        private String organizationCode; 
        private Long ownerId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String signName; 
        private String state; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(QuerySmsAuthorizationLetterRequest request) {
            super(request);
            this.authorizationLetterIdList = request.authorizationLetterIdList;
            this.organizationCode = request.organizationCode;
            this.ownerId = request.ownerId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.signName = request.signName;
            this.state = request.state;
            this.status = request.status;
        } 

        /**
         * <p>The list of authorization letter IDs.</p>
         */
        public Builder authorizationLetterIdList(java.util.List<Long> authorizationLetterIdList) {
            String authorizationLetterIdListShrink = shrink(authorizationLetterIdList, "AuthorizationLetterIdList", "json");
            this.putQueryParameter("AuthorizationLetterIdList", authorizationLetterIdListShrink);
            this.authorizationLetterIdList = authorizationLetterIdList;
            return this;
        }

        /**
         * <p>The unified social credit code of the authorizing party. The length cannot exceed 150 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>9****************A</p>
         */
        public Builder organizationCode(String organizationCode) {
            this.putQueryParameter("OrganizationCode", organizationCode);
            this.organizationCode = organizationCode;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The signature name. If the authorization scope includes multiple signatures when you create the authorization letter, the authorization letters that contain this signature are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Cainiao Network</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The review status of the authorization letter, which is related to the signature review status. Valid values:</p>
         * <ul>
         * <li><strong>INT</strong>: Pending review. The authorization letter is created and enters the review process after you submit a signature application.</li>
         * <li><strong>PASSED</strong>: Approved. When a signature in the authorized signature scope of the authorization letter is approved, the status of the authorization letter changes to PASSED.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PASSED</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("State", state);
            this.state = state;
            return this;
        }

        /**
         * <p>The availability status of the authorization letter, which is related to the validity period of the authorization letter. Valid values:</p>
         * <ul>
         * <li><strong>VALID</strong>: Available. The authorization letter is within its validity period.</li>
         * <li><strong>INVALID</strong>: Unavailable. The authorization letter has expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VALID</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public QuerySmsAuthorizationLetterRequest build() {
            return new QuerySmsAuthorizationLetterRequest(this);
        } 

    } 

}
