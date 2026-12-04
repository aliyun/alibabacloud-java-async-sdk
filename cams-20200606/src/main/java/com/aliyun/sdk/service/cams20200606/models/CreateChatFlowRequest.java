// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cams20200606.models;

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
 * {@link CreateChatFlowRequest} extends {@link RequestModel}
 *
 * <p>CreateChatFlowRequest</p>
 */
public class CreateChatFlowRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizCode")
    private String bizCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizExtend")
    private java.util.Map<String, ?> bizExtend;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreateFromFlowCode")
    private String createFromFlowCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreateFromFlowVersion")
    private String createFromFlowVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowTriggerType")
    private String flowTriggerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LifeCycleExtendData")
    @Deprecated
    private java.util.Map<String, String> lifeCycleExtendData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LifeCycleExtendDataV2")
    private java.util.Map<String, ?> lifeCycleExtendDataV2;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    private CreateChatFlowRequest(Builder builder) {
        super(builder);
        this.bizCode = builder.bizCode;
        this.bizExtend = builder.bizExtend;
        this.createFromFlowCode = builder.createFromFlowCode;
        this.createFromFlowVersion = builder.createFromFlowVersion;
        this.flowTriggerType = builder.flowTriggerType;
        this.lifeCycleExtendData = builder.lifeCycleExtendData;
        this.lifeCycleExtendDataV2 = builder.lifeCycleExtendDataV2;
        this.mode = builder.mode;
        this.ownerId = builder.ownerId;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateChatFlowRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizCode
     */
    public String getBizCode() {
        return this.bizCode;
    }

    /**
     * @return bizExtend
     */
    public java.util.Map<String, ?> getBizExtend() {
        return this.bizExtend;
    }

    /**
     * @return createFromFlowCode
     */
    public String getCreateFromFlowCode() {
        return this.createFromFlowCode;
    }

    /**
     * @return createFromFlowVersion
     */
    public String getCreateFromFlowVersion() {
        return this.createFromFlowVersion;
    }

    /**
     * @return flowTriggerType
     */
    public String getFlowTriggerType() {
        return this.flowTriggerType;
    }

    /**
     * @return lifeCycleExtendData
     */
    public java.util.Map<String, String> getLifeCycleExtendData() {
        return this.lifeCycleExtendData;
    }

    /**
     * @return lifeCycleExtendDataV2
     */
    public java.util.Map<String, ?> getLifeCycleExtendDataV2() {
        return this.lifeCycleExtendDataV2;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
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
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<CreateChatFlowRequest, Builder> {
        private String bizCode; 
        private java.util.Map<String, ?> bizExtend; 
        private String createFromFlowCode; 
        private String createFromFlowVersion; 
        private String flowTriggerType; 
        private java.util.Map<String, String> lifeCycleExtendData; 
        private java.util.Map<String, ?> lifeCycleExtendDataV2; 
        private String mode; 
        private Long ownerId; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(CreateChatFlowRequest request) {
            super(request);
            this.bizCode = request.bizCode;
            this.bizExtend = request.bizExtend;
            this.createFromFlowCode = request.createFromFlowCode;
            this.createFromFlowVersion = request.createFromFlowVersion;
            this.flowTriggerType = request.flowTriggerType;
            this.lifeCycleExtendData = request.lifeCycleExtendData;
            this.lifeCycleExtendDataV2 = request.lifeCycleExtendDataV2;
            this.mode = request.mode;
            this.ownerId = request.ownerId;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.title = request.title;
        } 

        /**
         * <p>The business tenant code. Default value: ALICOM_OPAAS.</p>
         * 
         * <strong>example:</strong>
         * <p>ALICOM_OPAAS</p>
         */
        public Builder bizCode(String bizCode) {
            this.putQueryParameter("BizCode", bizCode);
            this.bizCode = bizCode;
            return this;
        }

        /**
         * <p>The business extension information. Default value: an empty collection.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder bizExtend(java.util.Map<String, ?> bizExtend) {
            String bizExtendShrink = shrink(bizExtend, "BizExtend", "json");
            this.putQueryParameter("BizExtend", bizExtendShrink);
            this.bizExtend = bizExtend;
            return this;
        }

        /**
         * <p>The source flow code.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder createFromFlowCode(String createFromFlowCode) {
            this.putQueryParameter("CreateFromFlowCode", createFromFlowCode);
            this.createFromFlowCode = createFromFlowCode;
            return this;
        }

        /**
         * <p>The source flow version.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder createFromFlowVersion(String createFromFlowVersion) {
            this.putQueryParameter("CreateFromFlowVersion", createFromFlowVersion);
            this.createFromFlowVersion = createFromFlowVersion;
            return this;
        }

        /**
         * <p>The flow trigger type. Valid values:</p>
         * <ul>
         * <li>TriggeredManually</li>
         * <li>TriggeredByWhatsApp</li>
         * <li>TriggeredByMessenger</li>
         * <li>TriggeredByInstagram</li>
         * <li>TriggeredByViber</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TriggeredByWhatsApp</p>
         */
        public Builder flowTriggerType(String flowTriggerType) {
            this.putQueryParameter("FlowTriggerType", flowTriggerType);
            this.flowTriggerType = flowTriggerType;
            return this;
        }

        /**
         * <p>The lifecycle extension input parameters.</p>
         */
        public Builder lifeCycleExtendData(java.util.Map<String, String> lifeCycleExtendData) {
            String lifeCycleExtendDataShrink = shrink(lifeCycleExtendData, "LifeCycleExtendData", "json");
            this.putQueryParameter("LifeCycleExtendData", lifeCycleExtendDataShrink);
            this.lifeCycleExtendData = lifeCycleExtendData;
            return this;
        }

        /**
         * <p>The lifecycle extension input parameters.</p>
         */
        public Builder lifeCycleExtendDataV2(java.util.Map<String, ?> lifeCycleExtendDataV2) {
            String lifeCycleExtendDataV2Shrink = shrink(lifeCycleExtendDataV2, "LifeCycleExtendDataV2", "json");
            this.putQueryParameter("LifeCycleExtendDataV2", lifeCycleExtendDataV2Shrink);
            this.lifeCycleExtendDataV2 = lifeCycleExtendDataV2;
            return this;
        }

        /**
         * <p>The creation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>AI</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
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
         * <p>The remark of the flow.</p>
         * 
         * <strong>example:</strong>
         * <p>Trigger verification template delivery via API</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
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
         * <p>The title of the flow.</p>
         * 
         * <strong>example:</strong>
         * <p>WhatsApp auto-reply</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        @Override
        public CreateChatFlowRequest build() {
            return new CreateChatFlowRequest(this);
        } 

    } 

}
