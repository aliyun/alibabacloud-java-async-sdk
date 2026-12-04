// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link BatchSendMailRequest} extends {@link RequestModel}
 *
 * <p>BatchSendMailRequest</p>
 */
public class BatchSendMailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressType")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 1)
    private Integer addressType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClickTrace")
    private String clickTrace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainAuth")
    private Boolean domainAuth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Headers")
    private String headers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpPoolId")
    private String ipPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Receivers")
    private java.util.List<Receivers> receivers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReceiversName")
    private String receiversName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplyAddress")
    private String replyAddress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplyAddressAlias")
    private String replyAddressAlias;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagName")
    private String tagName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TemplateContent")
    private TemplateContent templateContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnSubscribeFilterLevel")
    private String unSubscribeFilterLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnSubscribeLinkType")
    private String unSubscribeLinkType;

    private BatchSendMailRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.addressType = builder.addressType;
        this.clickTrace = builder.clickTrace;
        this.domainAuth = builder.domainAuth;
        this.headers = builder.headers;
        this.ipPoolId = builder.ipPoolId;
        this.ownerId = builder.ownerId;
        this.receivers = builder.receivers;
        this.receiversName = builder.receiversName;
        this.replyAddress = builder.replyAddress;
        this.replyAddressAlias = builder.replyAddressAlias;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.tagName = builder.tagName;
        this.templateContent = builder.templateContent;
        this.templateName = builder.templateName;
        this.unSubscribeFilterLevel = builder.unSubscribeFilterLevel;
        this.unSubscribeLinkType = builder.unSubscribeLinkType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchSendMailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return addressType
     */
    public Integer getAddressType() {
        return this.addressType;
    }

    /**
     * @return clickTrace
     */
    public String getClickTrace() {
        return this.clickTrace;
    }

    /**
     * @return domainAuth
     */
    public Boolean getDomainAuth() {
        return this.domainAuth;
    }

    /**
     * @return headers
     */
    public String getHeaders() {
        return this.headers;
    }

    /**
     * @return ipPoolId
     */
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return receivers
     */
    public java.util.List<Receivers> getReceivers() {
        return this.receivers;
    }

    /**
     * @return receiversName
     */
    public String getReceiversName() {
        return this.receiversName;
    }

    /**
     * @return replyAddress
     */
    public String getReplyAddress() {
        return this.replyAddress;
    }

    /**
     * @return replyAddressAlias
     */
    public String getReplyAddressAlias() {
        return this.replyAddressAlias;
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
     * @return tagName
     */
    public String getTagName() {
        return this.tagName;
    }

    /**
     * @return templateContent
     */
    public TemplateContent getTemplateContent() {
        return this.templateContent;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return unSubscribeFilterLevel
     */
    public String getUnSubscribeFilterLevel() {
        return this.unSubscribeFilterLevel;
    }

    /**
     * @return unSubscribeLinkType
     */
    public String getUnSubscribeLinkType() {
        return this.unSubscribeLinkType;
    }

    public static final class Builder extends Request.Builder<BatchSendMailRequest, Builder> {
        private String accountName; 
        private Integer addressType; 
        private String clickTrace; 
        private Boolean domainAuth; 
        private String headers; 
        private String ipPoolId; 
        private Long ownerId; 
        private java.util.List<Receivers> receivers; 
        private String receiversName; 
        private String replyAddress; 
        private String replyAddressAlias; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String tagName; 
        private TemplateContent templateContent; 
        private String templateName; 
        private String unSubscribeFilterLevel; 
        private String unSubscribeLinkType; 

        private Builder() {
            super();
        } 

        private Builder(BatchSendMailRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.addressType = request.addressType;
            this.clickTrace = request.clickTrace;
            this.domainAuth = request.domainAuth;
            this.headers = request.headers;
            this.ipPoolId = request.ipPoolId;
            this.ownerId = request.ownerId;
            this.receivers = request.receivers;
            this.receiversName = request.receiversName;
            this.replyAddress = request.replyAddress;
            this.replyAddressAlias = request.replyAddressAlias;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.tagName = request.tagName;
            this.templateContent = request.templateContent;
            this.templateName = request.templateName;
            this.unSubscribeFilterLevel = request.unSubscribeFilterLevel;
            this.unSubscribeLinkType = request.unSubscribeLinkType;
        } 

        /**
         * <p>The sender address configured in the console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:test@example.com">test@example.com</a></p>
         */
        public Builder accountName(String accountName) {
            this.putQueryParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>Valid values:</p>
         * <ul>
         * <li>0: Random account.</li>
         * <li>1: Sender address.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder addressType(Integer addressType) {
            this.putQueryParameter("AddressType", addressType);
            this.addressType = addressType;
            return this;
        }

        /**
         * <p>Specifies whether to enable data tracking. Valid values:</p>
         * <ul>
         * <li>1: Enabled.</li>
         * <li>0: Disabled. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder clickTrace(String clickTrace) {
            this.putQueryParameter("ClickTrace", clickTrace);
            this.clickTrace = clickTrace;
            return this;
        }

        /**
         * <p>Specifies whether to enable domain-level authentication. Valid values:</p>
         * <ul>
         * <li><p>true: Enables domain-level authentication.</p>
         * </li>
         * <li><p>false: Disables domain-level authentication.</p>
         * </li>
         * </ul>
         * <p>This parameter is used only for domain-level authentication. Ignore this parameter for sender address-level authentication.</p>
         * <ol>
         * <li><p>Create the address <a href="mailto:domain-auth-created-by-system@example.com">domain-auth-created-by-system@example.com</a> in the console. Keep the prefix before @ fixed and use your own domain name as the suffix.</p>
         * </li>
         * <li></li>
         * </ol>
         * <p><strong>API scenario</strong></p>
         * <p>If AccountName is set to the domain name, the recipient sees <a href="mailto:domain-auth-created-by-system@example.com">domain-auth-created-by-system@example.com</a> as the sender.</p>
         * <p>If AccountName is set to a custom sender address of the domain name, the recipient sees the custom sender address as the sender.</p>
         * <p><strong>SMTP scenario</strong></p>
         * <p>a. Call the ModifyPWByDomain operation to set the domain name password.</p>
         * <p>b. Use the domain name and the set password for authentication. Pass a custom address, such as <a href="mailto:user@example.com">user@example.com</a>, as the actual sender in the mailfrom parameter. The recipient sees <a href="mailto:user@example.com">user@example.com</a> as the sender.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder domainAuth(Boolean domainAuth) {
            this.putQueryParameter("DomainAuth", domainAuth);
            this.domainAuth = domainAuth;
            return this;
        }

        /**
         * <p>The email header settings.</p>
         * <p>Both standard and non-standard fields must comply with the syntax requirements for headers in the standard. For API email sending, you can pass up to 10 headers through the headers field. Headers that exceed the limit are ignored. SMTP has no limit.</p>
         * <ol>
         * <li>Standard fields</li>
         * </ol>
         * <p>Message-ID, List-Unsubscribe, and List-Unsubscribe-Post.</p>
         * <p>Standard fields overwrite the original values in the email header.</p>
         * <ol start="2">
         * <li>Non-standard fields</li>
         * </ol>
         * <p>Case-insensitive.</p>
         * <p>a. Starts with X-User-: Not pushed to EventBridge (EB) or Message Service (MNS). This is required only for the API. SMTP allows any custom prefix.</p>
         * <p>b. Starts with X-User-Notify-: Pushed to EB and MNS. Supported by both the API and SMTP.</p>
         * <p>When pushed to EB or MNS, the header field includes these fields.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;Message-ID&quot;: &quot;<a href="mailto:d52ce63e-a0d5-4f95-b6a9-e1256a44f5fb@example.net">d52ce63e-a0d5-4f95-b6a9-e1256a44f5fb@example.net</a>&quot;,
         *       &quot;X-User-UID1&quot;: &quot;UID-1-000001&quot;,
         *       &quot;X-User-UID2&quot;: &quot;UID-2-000001&quot;,
         *       &quot;X-User-Notify-UID1&quot;: &quot;UID-3-000001&quot;,
         *       &quot;X-User-Notify-UID2&quot;: &quot;UID-4-000001&quot;</p>
         * <p>}</p>
         */
        public Builder headers(String headers) {
            this.putQueryParameter("Headers", headers);
            this.headers = headers;
            return this;
        }

        /**
         * <p>The ID of the independent IP address pool. Users who have purchased independent IP addresses can use this parameter to specify the outbound IP address for this email sending.</p>
         * 
         * <strong>example:</strong>
         * <p>e4xxxxxe-4xx0-4xx3-8xxa-74cxxxxx1cef</p>
         */
        public Builder ipPoolId(String ipPoolId) {
            this.putQueryParameter("IpPoolId", ipPoolId);
            this.ipPoolId = ipPoolId;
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
         * <p>The recipient list. The number of recipients cannot exceed 100. This parameter and ReceiversName are mutually exclusive. If both Receivers and ReceiversName are specified, ReceiversName takes precedence. Example: [{&quot;To&quot;:[&quot;<a href="mailto:Jackie@example.com">Jackie@example.com</a>&quot;],&quot;TemplateData&quot;:{&quot;UserName&quot;:&quot;Jackie&quot;}},{&quot;To&quot;:[&quot;<a href="mailto:Tom@example.com">Tom@example.com</a>&quot;],&quot;TemplateData&quot;:{&quot;UserName&quot;:&quot;Tom&quot;}}]</p>
         */
        public Builder receivers(java.util.List<Receivers> receivers) {
            String receiversShrink = shrink(receivers, "Receivers", "json");
            this.putBodyParameter("Receivers", receiversShrink);
            this.receivers = receivers;
            return this;
        }

        /**
         * <p>The name of the pre-created recipient list to which recipients have been uploaded.</p>
         * <p>Note:</p>
         * <p>The number of recipients in the list must not exceed the remaining daily quota. Otherwise, the email sending fails.</p>
         * <p>The recipient list must not be deleted for at least 10 minutes after the task is triggered. Otherwise, the email sending may fail.</p>
         * 
         * <strong>example:</strong>
         * <p>test2</p>
         */
        public Builder receiversName(String receiversName) {
            this.putQueryParameter("ReceiversName", receiversName);
            this.receiversName = receiversName;
            return this;
        }

        /**
         * <p>The reply-to address.</p>
         * 
         * <strong>example:</strong>
         * <p>test2***@example.net</p>
         */
        public Builder replyAddress(String replyAddress) {
            this.putQueryParameter("ReplyAddress", replyAddress);
            this.replyAddress = replyAddress;
            return this;
        }

        /**
         * <p>The alias of the reply-to address.</p>
         * 
         * <strong>example:</strong>
         * <p>Xiaohong</p>
         */
        public Builder replyAddressAlias(String replyAddressAlias) {
            this.putQueryParameter("ReplyAddressAlias", replyAddressAlias);
            this.replyAddressAlias = replyAddressAlias;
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
         * <p>The name of the email tag.</p>
         * 
         * <strong>example:</strong>
         * <p>test3</p>
         */
        public Builder tagName(String tagName) {
            this.putQueryParameter("TagName", tagName);
            this.tagName = tagName;
            return this;
        }

        /**
         * <p>The custom email content. You can directly specify the content to send without creating a template in advance. This parameter and TemplateName are mutually exclusive. If both TemplateContent and TemplateName are specified, TemplateName takes precedence.</p>
         */
        public Builder templateContent(TemplateContent templateContent) {
            String templateContentShrink = shrink(templateContent, "TemplateContent", "json");
            this.putBodyParameter("TemplateContent", templateContentShrink);
            this.templateContent = templateContent;
            return this;
        }

        /**
         * <p>The name of the pre-created and approved template.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("TemplateName", templateName);
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The filtering level. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. Valid values:</p>
         * <ul>
         * <li>disabled: Does not filter.</li>
         * <li>default: Uses the default policy. Bulk addresses are filtered at the sender address level.</li>
         * <li>mailfrom: Filtered at the sender address level.</li>
         * <li>mailfrom_domain: Filtered at the sender domain name level.</li>
         * <li>edm_id: Filtered at the account level.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>mailfrom_domain</p>
         */
        public Builder unSubscribeFilterLevel(String unSubscribeFilterLevel) {
            this.putQueryParameter("UnSubscribeFilterLevel", unSubscribeFilterLevel);
            this.unSubscribeFilterLevel = unSubscribeFilterLevel;
            return this;
        }

        /**
         * <p>The type of the generated unsubscribe link. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. Valid values:</p>
         * <ul>
         * <li>disabled: Does not generate an unsubscribe link.</li>
         * <li>default: Uses the default policy. An unsubscribe link is generated when a bulk sender address sends emails to specific domain names, such as those containing the keywords &quot;gmail&quot;, &quot;yahoo&quot;, &quot;google&quot;, &quot;aol.com&quot;, &quot;hotmail&quot;, &quot;outlook&quot;, and &quot;ymail.com&quot;. The display language is automatically identified based on the recipient&quot;s browser settings.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder unSubscribeLinkType(String unSubscribeLinkType) {
            this.putQueryParameter("UnSubscribeLinkType", unSubscribeLinkType);
            this.unSubscribeLinkType = unSubscribeLinkType;
            return this;
        }

        @Override
        public BatchSendMailRequest build() {
            return new BatchSendMailRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchSendMailRequest} extends {@link TeaModel}
     *
     * <p>BatchSendMailRequest</p>
     */
    public static class Receivers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TemplateData")
        private java.util.Map<String, String> templateData;

        @com.aliyun.core.annotation.NameInMap("To")
        private java.util.List<String> to;

        private Receivers(Builder builder) {
            this.templateData = builder.templateData;
            this.to = builder.to;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Receivers create() {
            return builder().build();
        }

        /**
         * @return templateData
         */
        public java.util.Map<String, String> getTemplateData() {
            return this.templateData;
        }

        /**
         * @return to
         */
        public java.util.List<String> getTo() {
            return this.to;
        }

        public static final class Builder {
            private java.util.Map<String, String> templateData; 
            private java.util.List<String> to; 

            private Builder() {
            } 

            private Builder(Receivers model) {
                this.templateData = model.templateData;
                this.to = model.to;
            } 

            /**
             * <p>The email template parameters, which are of the JSON map data type.</p>
             */
            public Builder templateData(java.util.Map<String, String> templateData) {
                this.templateData = templateData;
                return this;
            }

            /**
             * <p>The recipient list, which is an array.</p>
             */
            public Builder to(java.util.List<String> to) {
                this.to = to;
                return this;
            }

            public Receivers build() {
                return new Receivers(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchSendMailRequest} extends {@link TeaModel}
     *
     * <p>BatchSendMailRequest</p>
     */
    public static class TemplateContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("HtmlBody")
        private String htmlBody;

        @com.aliyun.core.annotation.NameInMap("Subject")
        private String subject;

        @com.aliyun.core.annotation.NameInMap("TextBody")
        private String textBody;

        private TemplateContent(Builder builder) {
            this.alias = builder.alias;
            this.htmlBody = builder.htmlBody;
            this.subject = builder.subject;
            this.textBody = builder.textBody;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TemplateContent create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return htmlBody
         */
        public String getHtmlBody() {
            return this.htmlBody;
        }

        /**
         * @return subject
         */
        public String getSubject() {
            return this.subject;
        }

        /**
         * @return textBody
         */
        public String getTextBody() {
            return this.textBody;
        }

        public static final class Builder {
            private String alias; 
            private String htmlBody; 
            private String subject; 
            private String textBody; 

            private Builder() {
            } 

            private Builder(TemplateContent model) {
                this.alias = model.alias;
                this.htmlBody = model.htmlBody;
                this.subject = model.subject;
                this.textBody = model.textBody;
            } 

            /**
             * <p>The display name of the sender.</p>
             * 
             * <strong>example:</strong>
             * <p>Jackie</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The HTML body of the email. Note: HtmlBody and TextBody are for different types of email content. You must specify one of them. The new SDK limits the Body parameter to approximately 8 MB (Java 1.4.0 and later, Python 3 1.4.0 and later, PHP 1.4.0 and later).</p>
             * 
             * <strong>example:</strong>
             * <h1>10% off storewide, today only</h1>
             */
            public Builder htmlBody(String htmlBody) {
                this.htmlBody = htmlBody;
                return this;
            }

            /**
             * <p>The subject of the email.</p>
             * 
             * <strong>example:</strong>
             * <p>Black Friday, exclusive discounts are here</p>
             */
            public Builder subject(String subject) {
                this.subject = subject;
                return this;
            }

            /**
             * <p>The text body of the email. Note: HtmlBody and TextBody are for different types of email content. You must specify one of them. The new SDK limits the Body parameter to approximately 8 MB (Java 1.4.0 and later, Python 3 1.4.0 and later, PHP 1.4.0 and later).</p>
             * 
             * <strong>example:</strong>
             * <p>10% off storewide, today only</p>
             */
            public Builder textBody(String textBody) {
                this.textBody = textBody;
                return this;
            }

            public TemplateContent build() {
                return new TemplateContent(this);
            } 

        } 

    }
}
