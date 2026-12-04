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
 * {@link ListChatappMessageRequest} extends {@link RequestModel}
 *
 * <p>ListChatappMessageRequest</p>
 */
public class ListChatappMessageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String businessNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String channelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientAcceptStatus")
    private String clientAcceptStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustSpaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String custSpaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimeStr")
    private String endTimeStr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventAction")
    private String eventAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupMessageId")
    private String groupMessageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MessageItem")
    private String messageItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MessageStatus")
    private String messageStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Page")
    @com.aliyun.core.annotation.Validation(required = true)
    private Page page;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimeStr")
    private String startTimeStr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserNumber")
    private String userNumber;

    private ListChatappMessageRequest(Builder builder) {
        super(builder);
        this.businessNumber = builder.businessNumber;
        this.channelType = builder.channelType;
        this.clientAcceptStatus = builder.clientAcceptStatus;
        this.custSpaceId = builder.custSpaceId;
        this.endTime = builder.endTime;
        this.endTimeStr = builder.endTimeStr;
        this.eventAction = builder.eventAction;
        this.groupMessageId = builder.groupMessageId;
        this.messageItem = builder.messageItem;
        this.messageStatus = builder.messageStatus;
        this.ownerId = builder.ownerId;
        this.page = builder.page;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.startTime = builder.startTime;
        this.startTimeStr = builder.startTimeStr;
        this.templateCode = builder.templateCode;
        this.userNumber = builder.userNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListChatappMessageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessNumber
     */
    public String getBusinessNumber() {
        return this.businessNumber;
    }

    /**
     * @return channelType
     */
    public String getChannelType() {
        return this.channelType;
    }

    /**
     * @return clientAcceptStatus
     */
    public String getClientAcceptStatus() {
        return this.clientAcceptStatus;
    }

    /**
     * @return custSpaceId
     */
    public String getCustSpaceId() {
        return this.custSpaceId;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return endTimeStr
     */
    public String getEndTimeStr() {
        return this.endTimeStr;
    }

    /**
     * @return eventAction
     */
    public String getEventAction() {
        return this.eventAction;
    }

    /**
     * @return groupMessageId
     */
    public String getGroupMessageId() {
        return this.groupMessageId;
    }

    /**
     * @return messageItem
     */
    public String getMessageItem() {
        return this.messageItem;
    }

    /**
     * @return messageStatus
     */
    public String getMessageStatus() {
        return this.messageStatus;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return page
     */
    public Page getPage() {
        return this.page;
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
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return startTimeStr
     */
    public String getStartTimeStr() {
        return this.startTimeStr;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return userNumber
     */
    public String getUserNumber() {
        return this.userNumber;
    }

    public static final class Builder extends Request.Builder<ListChatappMessageRequest, Builder> {
        private String businessNumber; 
        private String channelType; 
        private String clientAcceptStatus; 
        private String custSpaceId; 
        private Long endTime; 
        private String endTimeStr; 
        private String eventAction; 
        private String groupMessageId; 
        private String messageItem; 
        private String messageStatus; 
        private Long ownerId; 
        private Page page; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private Long startTime; 
        private String startTimeStr; 
        private String templateCode; 
        private String userNumber; 

        private Builder() {
            super();
        } 

        private Builder(ListChatappMessageRequest request) {
            super(request);
            this.businessNumber = request.businessNumber;
            this.channelType = request.channelType;
            this.clientAcceptStatus = request.clientAcceptStatus;
            this.custSpaceId = request.custSpaceId;
            this.endTime = request.endTime;
            this.endTimeStr = request.endTimeStr;
            this.eventAction = request.eventAction;
            this.groupMessageId = request.groupMessageId;
            this.messageItem = request.messageItem;
            this.messageStatus = request.messageStatus;
            this.ownerId = request.ownerId;
            this.page = request.page;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.startTime = request.startTime;
            this.startTimeStr = request.startTimeStr;
            this.templateCode = request.templateCode;
            this.userNumber = request.userNumber;
        } 

        /**
         * <p>The business phone number.</p>
         * <ul>
         * <li>For a WhatsApp channel, you can view the business phone number on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>WABA Management</strong> &gt; <strong>Number Management</strong> page.</li>
         * </ul>
         * <p>&lt;props=&quot;intl&quot;&gt;- For a Viber channel, you can view the Service ID on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Service Account Management</strong> page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8613800****</p>
         */
        public Builder businessNumber(String businessNumber) {
            this.putQueryParameter("BusinessNumber", businessNumber);
            this.businessNumber = businessNumber;
            return this;
        }

        /**
         * <p>The channel type. Valid values:</p>
         * <ul>
         * <li><p><strong>whatsapp</strong>.</p>
         * </li>
         * <li><p><strong>viber</strong>.</p>
         * </li>
         * </ul>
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
         * <p>The user reception status.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder clientAcceptStatus(String clientAcceptStatus) {
            this.putQueryParameter("ClientAcceptStatus", clientAcceptStatus);
            this.clientAcceptStatus = clientAcceptStatus;
            return this;
        }

        /**
         * <p>The space ID of the ISV sub-customer or the instance ID of the direct customer. You can view the space ID on the <a href="https://chatapp.console.aliyun.com/CustomerList">Channel Management</a> page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cams-************</p>
         */
        public Builder custSpaceId(String custSpaceId) {
            this.putQueryParameter("CustSpaceId", custSpaceId);
            this.custSpaceId = custSpaceId;
            return this;
        }

        /**
         * <p>The end time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1727057232686</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The end time. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-30 00:00:00</p>
         */
        public Builder endTimeStr(String endTimeStr) {
            this.putQueryParameter("EndTimeStr", endTimeStr);
            this.endTimeStr = endTimeStr;
            return this;
        }

        /**
         * <p>The message type. Valid values:</p>
         * <ul>
         * <li>DOWN: Downstream message.</li>
         * <li>UP: Upstream message.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>UP</p>
         */
        public Builder eventAction(String eventAction) {
            this.putQueryParameter("EventAction", eventAction);
            this.eventAction = eventAction;
            return this;
        }

        /**
         * <p>The batch message ID. You can view the batch message ID on the <a href="https://chatapp.console.alibabacloud.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Message List</strong> &gt; <strong>Batch Send List</strong> page.</p>
         * 
         * <strong>example:</strong>
         * <p>9292****</p>
         */
        public Builder groupMessageId(String groupMessageId) {
            this.putQueryParameter("GroupMessageId", groupMessageId);
            this.groupMessageId = groupMessageId;
            return this;
        }

        /**
         * <p>The message item.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder messageItem(String messageItem) {
            this.putQueryParameter("MessageItem", messageItem);
            this.messageItem = messageItem;
            return this;
        }

        /**
         * <p>The message status.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder messageStatus(String messageStatus) {
            this.putQueryParameter("MessageStatus", messageStatus);
            this.messageStatus = messageStatus;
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
         * <p>The pagination parameter object.</p>
         * <p>This parameter is required.</p>
         */
        public Builder page(Page page) {
            String pageShrink = shrink(page, "Page", "json");
            this.putQueryParameter("Page", pageShrink);
            this.page = page;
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
         * <p>The start time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1727057232686</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The start time. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-01-01 00:00:00</p>
         */
        public Builder startTimeStr(String startTimeStr) {
            this.putQueryParameter("StartTimeStr", startTimeStr);
            this.startTimeStr = startTimeStr;
            return this;
        }

        /**
         * <p>The template code. You can view the template code on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Template Design</strong> page.</p>
         * 
         * <strong>example:</strong>
         * <p>9938***</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The user phone number. This is the phone number that you imported when sending messages on the <a href="https://chatapp.console.aliyun.com/CustomerList"><strong>Channel Management</strong></a> &gt; <strong>Management</strong> &gt; <strong>Send Messages</strong> page.</p>
         * 
         * <strong>example:</strong>
         * <p>86138***</p>
         */
        public Builder userNumber(String userNumber) {
            this.putQueryParameter("UserNumber", userNumber);
            this.userNumber = userNumber;
            return this;
        }

        @Override
        public ListChatappMessageRequest build() {
            return new ListChatappMessageRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListChatappMessageRequest} extends {@link TeaModel}
     *
     * <p>ListChatappMessageRequest</p>
     */
    public static class Page extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Index")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long index;

        @com.aliyun.core.annotation.NameInMap("Size")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long size;

        private Page(Builder builder) {
            this.index = builder.index;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Page create() {
            return builder().build();
        }

        /**
         * @return index
         */
        public Long getIndex() {
            return this.index;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        public static final class Builder {
            private Long index; 
            private Long size; 

            private Builder() {
            } 

            private Builder(Page model) {
                this.index = model.index;
                this.size = model.size;
            } 

            /**
             * <p>The page number.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder index(Long index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            public Page build() {
                return new Page(this);
            } 

        } 

    }
}
