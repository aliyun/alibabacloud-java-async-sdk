// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20171214.models;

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
 * {@link ModifyAccountRelationRequest} extends {@link RequestModel}
 *
 * <p>ModifyAccountRelationRequest</p>
 */
public class ModifyAccountRelationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChildNick")
    private String childNick;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChildUserId")
    @com.aliyun.core.annotation.Validation()
    private Long childUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParentUserId")
    @com.aliyun.core.annotation.Validation()
    private Long parentUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PermissionCodes")
    private java.util.List<String> permissionCodes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelationId")
    private Long relationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelationOperation")
    @com.aliyun.core.annotation.Validation(required = true)
    private String relationOperation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelationType")
    private String relationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleCodes")
    private java.util.List<String> roleCodes;

    private ModifyAccountRelationRequest(Builder builder) {
        super(builder);
        this.childNick = builder.childNick;
        this.childUserId = builder.childUserId;
        this.parentUserId = builder.parentUserId;
        this.permissionCodes = builder.permissionCodes;
        this.relationId = builder.relationId;
        this.relationOperation = builder.relationOperation;
        this.relationType = builder.relationType;
        this.requestId = builder.requestId;
        this.roleCodes = builder.roleCodes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAccountRelationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return childNick
     */
    public String getChildNick() {
        return this.childNick;
    }

    /**
     * @return childUserId
     */
    public Long getChildUserId() {
        return this.childUserId;
    }

    /**
     * @return parentUserId
     */
    public Long getParentUserId() {
        return this.parentUserId;
    }

    /**
     * @return permissionCodes
     */
    public java.util.List<String> getPermissionCodes() {
        return this.permissionCodes;
    }

    /**
     * @return relationId
     */
    public Long getRelationId() {
        return this.relationId;
    }

    /**
     * @return relationOperation
     */
    public String getRelationOperation() {
        return this.relationOperation;
    }

    /**
     * @return relationType
     */
    public String getRelationType() {
        return this.relationType;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return roleCodes
     */
    public java.util.List<String> getRoleCodes() {
        return this.roleCodes;
    }

    public static final class Builder extends Request.Builder<ModifyAccountRelationRequest, Builder> {
        private String childNick; 
        private Long childUserId; 
        private Long parentUserId; 
        private java.util.List<String> permissionCodes; 
        private Long relationId; 
        private String relationOperation; 
        private String relationType; 
        private String requestId; 
        private java.util.List<String> roleCodes; 

        private Builder() {
            super();
        } 

        private Builder(ModifyAccountRelationRequest request) {
            super(request);
            this.childNick = request.childNick;
            this.childUserId = request.childUserId;
            this.parentUserId = request.parentUserId;
            this.permissionCodes = request.permissionCodes;
            this.relationId = request.relationId;
            this.relationOperation = request.relationOperation;
            this.relationType = request.relationType;
            this.requestId = request.requestId;
            this.roleCodes = request.roleCodes;
        } 

        /**
         * <p>The display name, which is displayed on the page to clarify the account usage scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>User nickname</p>
         */
        public Builder childNick(String childNick) {
            this.putQueryParameter("ChildNick", childNick);
            this.childNick = childNick;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account UID of the linked account.</p>
         * 
         * <strong>example:</strong>
         * <p>1512996702208737</p>
         */
        public Builder childUserId(Long childUserId) {
            this.putQueryParameter("ChildUserId", childUserId);
            this.childUserId = childUserId;
            return this;
        }

        /**
         * <p>The Alibaba Cloud UID of the main account.</p>
         * 
         * <strong>example:</strong>
         * <p>1738376485192612</p>
         */
        public Builder parentUserId(Long parentUserId) {
            this.putQueryParameter("ParentUserId", parentUserId);
            this.parentUserId = parentUserId;
            return this;
        }

        /**
         * <p>The permissions that can be updated. Valid values:</p>
         * <ul>
         * <li>SYNCHRONIZE_FINANCE_IDENTITY: Allows synchronizing the credit-based payment identity to the linked account.</li>
         * <li>SYNCHRONIZE_FINANCE_DISCOUNT_POLICY_TO_TARGET: Allows synchronizing discounts to the linked account.</li>
         * <li>FORBID_WITHDRAW_CASH: Prohibits the linked account from withdrawing the balance.</li>
         * <li>FORBID_MANAGE_INVOICE: Prohibits the linked account from managing invoices.</li>
         * <li>CHECK_FINANCE_INFO: Allows viewing the account linking information.</li>
         * <li>MANAGE_TARGET_INVOICE: Allows managing invoices of the target account.</li>
         * <li>CHECK_TARGET_CONSUMPTION: Allows viewing the consumption information of the linked account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;SYNCHRONIZE_FINANCE_IDENTITY&quot;]</p>
         */
        public Builder permissionCodes(java.util.List<String> permissionCodes) {
            this.putQueryParameter("PermissionCodes", permissionCodes);
            this.permissionCodes = permissionCodes;
            return this;
        }

        /**
         * <p>The relationship ID. Obtain the value from the relationId field returned by the QueryRelationList operation.</p>
         * 
         * <strong>example:</strong>
         * <p>51463</p>
         */
        public Builder relationId(Long relationId) {
            this.putQueryParameter("RelationId", relationId);
            this.relationId = relationId;
            return this;
        }

        /**
         * <p>The update action. Valid values:</p>
         * <ul>
         * <li>ADD: add</li>
         * <li>DELETE: delete</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ADD</p>
         */
        public Builder relationOperation(String relationOperation) {
            this.putQueryParameter("RelationOperation", relationOperation);
            this.relationOperation = relationOperation;
            return this;
        }

        /**
         * <p>The relationship type. Currently, only enterprise_group is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise_group</p>
         */
        public Builder relationType(String relationType) {
            this.putQueryParameter("RelationType", relationType);
            this.relationType = relationType;
            return this;
        }

        /**
         * <p>The unique request ID, which is used to identify the request and facilitate troubleshooting.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>request_id</p>
         */
        public Builder requestId(String requestId) {
            this.putQueryParameter("RequestId", requestId);
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Role update is not currently supported.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;trusteeship&quot;]</p>
         */
        public Builder roleCodes(java.util.List<String> roleCodes) {
            this.putQueryParameter("RoleCodes", roleCodes);
            this.roleCodes = roleCodes;
            return this;
        }

        @Override
        public ModifyAccountRelationRequest build() {
            return new ModifyAccountRelationRequest(this);
        } 

    } 

}
