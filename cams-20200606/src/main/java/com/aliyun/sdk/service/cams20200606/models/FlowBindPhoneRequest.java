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
 * {@link FlowBindPhoneRequest} extends {@link RequestModel}
 *
 * <p>FlowBindPhoneRequest</p>
 */
public class FlowBindPhoneRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelCode")
    private String channelCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String channelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String flowCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowVersion")
    private String flowVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MultiWabaPhoneNumbers")
    private java.util.List<MultiWabaPhoneNumbers> multiWabaPhoneNumbers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumbers")
    private java.util.List<String> phoneNumbers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WabaId")
    private String wabaId;

    private FlowBindPhoneRequest(Builder builder) {
        super(builder);
        this.channelCode = builder.channelCode;
        this.channelType = builder.channelType;
        this.flowCode = builder.flowCode;
        this.flowVersion = builder.flowVersion;
        this.multiWabaPhoneNumbers = builder.multiWabaPhoneNumbers;
        this.ownerId = builder.ownerId;
        this.phoneNumbers = builder.phoneNumbers;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.wabaId = builder.wabaId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FlowBindPhoneRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channelCode
     */
    public String getChannelCode() {
        return this.channelCode;
    }

    /**
     * @return channelType
     */
    public String getChannelType() {
        return this.channelType;
    }

    /**
     * @return flowCode
     */
    public String getFlowCode() {
        return this.flowCode;
    }

    /**
     * @return flowVersion
     */
    public String getFlowVersion() {
        return this.flowVersion;
    }

    /**
     * @return multiWabaPhoneNumbers
     */
    public java.util.List<MultiWabaPhoneNumbers> getMultiWabaPhoneNumbers() {
        return this.multiWabaPhoneNumbers;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return phoneNumbers
     */
    public java.util.List<String> getPhoneNumbers() {
        return this.phoneNumbers;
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
     * @return wabaId
     */
    public String getWabaId() {
        return this.wabaId;
    }

    public static final class Builder extends Request.Builder<FlowBindPhoneRequest, Builder> {
        private String channelCode; 
        private String channelType; 
        private String flowCode; 
        private String flowVersion; 
        private java.util.List<MultiWabaPhoneNumbers> multiWabaPhoneNumbers; 
        private Long ownerId; 
        private java.util.List<String> phoneNumbers; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String wabaId; 

        private Builder() {
            super();
        } 

        private Builder(FlowBindPhoneRequest request) {
            super(request);
            this.channelCode = request.channelCode;
            this.channelType = request.channelType;
            this.flowCode = request.flowCode;
            this.flowVersion = request.flowVersion;
            this.multiWabaPhoneNumbers = request.multiWabaPhoneNumbers;
            this.ownerId = request.ownerId;
            this.phoneNumbers = request.phoneNumbers;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.wabaId = request.wabaId;
        } 

        /**
         * <p>The message channel code, which is the channel ID. You can view the channel ID on the <a href="https://chatapp.console.aliyun.com/ChannelsManagement">Channel Management</a> page.</p>
         * 
         * <strong>example:</strong>
         * <p>cams-8c8*********</p>
         */
        public Builder channelCode(String channelCode) {
            this.putQueryParameter("ChannelCode", channelCode);
            this.channelCode = channelCode;
            return this;
        }

        /**
         * <p>The message channel type. Valid values:</p>
         * <ul>
         * <li>INSTAGRAM</li>
         * <li>WHATSAPP</li>
         * <li>MESSENGER</li>
         * </ul>
         * <p>&lt;props=&quot;intl&quot;&gt;- VIBER</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WHATSAPP</p>
         */
        public Builder channelType(String channelType) {
            this.putQueryParameter("ChannelType", channelType);
            this.channelType = channelType;
            return this;
        }

        /**
         * <p>The flow code. You can view the flow code in the <a href="https://chatapp.console.aliyun.com/ChatFlowBuilder">Flow Editor</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9ccc41**************************</p>
         */
        public Builder flowCode(String flowCode) {
            this.putQueryParameter("FlowCode", flowCode);
            this.flowCode = flowCode;
            return this;
        }

        /**
         * <p>The flow version. To view the flow version, click the flow name in the <a href="https://chatapp.console.aliyun.com/ChatFlowBuilder">Flow Editor</a> to go to the canvas page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder flowVersion(String flowVersion) {
            this.putQueryParameter("FlowVersion", flowVersion);
            this.flowVersion = flowVersion;
            return this;
        }

        /**
         * <p>The multi-WABA binding.</p>
         */
        public Builder multiWabaPhoneNumbers(java.util.List<MultiWabaPhoneNumbers> multiWabaPhoneNumbers) {
            String multiWabaPhoneNumbersShrink = shrink(multiWabaPhoneNumbers, "MultiWabaPhoneNumbers", "json");
            this.putQueryParameter("MultiWabaPhoneNumbers", multiWabaPhoneNumbersShrink);
            this.multiWabaPhoneNumbers = multiWabaPhoneNumbers;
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
         * <p>The list of phone numbers, Page IDs, or account IDs&lt;props=&quot;intl&quot;&gt;, or service IDs under the channel instance.</p>
         */
        public Builder phoneNumbers(java.util.List<String> phoneNumbers) {
            String phoneNumbersShrink = shrink(phoneNumbers, "PhoneNumbers", "json");
            this.putQueryParameter("PhoneNumbers", phoneNumbersShrink);
            this.phoneNumbers = phoneNumbers;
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
         * <p>The WABA account ID, Page ID, or account ID&lt;props=&quot;intl&quot;&gt;, or service ID.</p>
         * <ul>
         * <li><p>If the ChannelType parameter is set to WHATSAPP, specify the WABA account ID. You can view the WABA account ID by choosing <a href="https://chatapp.console.aliyun.com/ChannelsManagement"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>WABA Management</strong>.</p>
         * </li>
         * <li><p>If the ChannelType parameter is not set to WHATSAPP, specify the Page ID for MESSENGER, the account ID for INSTAGRAM&lt;props=&quot;intl&quot;&gt;, or the service ID for VIBER.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1952************</p>
         */
        public Builder wabaId(String wabaId) {
            this.putQueryParameter("WabaId", wabaId);
            this.wabaId = wabaId;
            return this;
        }

        @Override
        public FlowBindPhoneRequest build() {
            return new FlowBindPhoneRequest(this);
        } 

    } 

    /**
     * 
     * {@link FlowBindPhoneRequest} extends {@link TeaModel}
     *
     * <p>FlowBindPhoneRequest</p>
     */
    public static class MultiWabaPhoneNumbers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChannelCode")
        private String channelCode;

        @com.aliyun.core.annotation.NameInMap("PhoneNumbers")
        private java.util.List<String> phoneNumbers;

        @com.aliyun.core.annotation.NameInMap("WabaId")
        private String wabaId;

        private MultiWabaPhoneNumbers(Builder builder) {
            this.channelCode = builder.channelCode;
            this.phoneNumbers = builder.phoneNumbers;
            this.wabaId = builder.wabaId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MultiWabaPhoneNumbers create() {
            return builder().build();
        }

        /**
         * @return channelCode
         */
        public String getChannelCode() {
            return this.channelCode;
        }

        /**
         * @return phoneNumbers
         */
        public java.util.List<String> getPhoneNumbers() {
            return this.phoneNumbers;
        }

        /**
         * @return wabaId
         */
        public String getWabaId() {
            return this.wabaId;
        }

        public static final class Builder {
            private String channelCode; 
            private java.util.List<String> phoneNumbers; 
            private String wabaId; 

            private Builder() {
            } 

            private Builder(MultiWabaPhoneNumbers model) {
                this.channelCode = model.channelCode;
                this.phoneNumbers = model.phoneNumbers;
                this.wabaId = model.wabaId;
            } 

            /**
             * <p>The channel code.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value Sample value</p>
             */
            public Builder channelCode(String channelCode) {
                this.channelCode = channelCode;
                return this;
            }

            /**
             * <p>The phone number list.</p>
             */
            public Builder phoneNumbers(java.util.List<String> phoneNumbers) {
                this.phoneNumbers = phoneNumbers;
                return this;
            }

            /**
             * <p>wabaId</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value Sample value</p>
             */
            public Builder wabaId(String wabaId) {
                this.wabaId = wabaId;
                return this;
            }

            public MultiWabaPhoneNumbers build() {
                return new MultiWabaPhoneNumbers(this);
            } 

        } 

    }
}
