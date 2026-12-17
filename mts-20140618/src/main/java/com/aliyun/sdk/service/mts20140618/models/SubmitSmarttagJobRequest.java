// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link SubmitSmarttagJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitSmarttagJobRequest</p>
 */
public class SubmitSmarttagJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContentAddr")
    private String contentAddr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContentType")
    private String contentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NotifyUrl")
    private String notifyUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PipelineId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String pipelineId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Priority")
    private String priority;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private String templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    @com.aliyun.core.annotation.Validation(required = true)
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private SubmitSmarttagJobRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.contentAddr = builder.contentAddr;
        this.contentType = builder.contentType;
        this.input = builder.input;
        this.notifyUrl = builder.notifyUrl;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.params = builder.params;
        this.pipelineId = builder.pipelineId;
        this.priority = builder.priority;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.templateId = builder.templateId;
        this.title = builder.title;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitSmarttagJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return contentAddr
     */
    public String getContentAddr() {
        return this.contentAddr;
    }

    /**
     * @return contentType
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return notifyUrl
     */
    public String getNotifyUrl() {
        return this.notifyUrl;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return params
     */
    public String getParams() {
        return this.params;
    }

    /**
     * @return pipelineId
     */
    public String getPipelineId() {
        return this.pipelineId;
    }

    /**
     * @return priority
     */
    public String getPriority() {
        return this.priority;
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
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitSmarttagJobRequest, Builder> {
        private String content; 
        private String contentAddr; 
        private String contentType; 
        private String input; 
        private String notifyUrl; 
        private String ownerAccount; 
        private Long ownerId; 
        private String params; 
        private String pipelineId; 
        private String priority; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String templateId; 
        private String title; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitSmarttagJobRequest request) {
            super(request);
            this.content = request.content;
            this.contentAddr = request.contentAddr;
            this.contentType = request.contentType;
            this.input = request.input;
            this.notifyUrl = request.notifyUrl;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.params = request.params;
            this.pipelineId = request.pipelineId;
            this.priority = request.priority;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.templateId = request.templateId;
            this.title = request.title;
            this.userData = request.userData;
        } 

        /**
         * <p>The description of the video content. The description supports Chinese characters, English letters, digits, and hyphens (-). It cannot start with a special character and cannot exceed 1 KB in length.</p>
         * 
         * <strong>example:</strong>
         * <p>example content ****</p>
         */
        public Builder content(String content) {
            this.putQueryParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://exampleBucket.oss-cn-shanghai.aliyuncs.com/mps-test/ai-tag.mp4">http://exampleBucket.oss-cn-shanghai.aliyuncs.com/mps-test/ai-tag.mp4</a></p>
         */
        public Builder contentAddr(String contentAddr) {
            this.putQueryParameter("ContentAddr", contentAddr);
            this.contentAddr = contentAddr;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>application/zip</p>
         */
        public Builder contentType(String contentType) {
            this.putQueryParameter("ContentType", contentType);
            this.contentType = contentType;
            return this;
        }

        /**
         * Input.
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The callback URL. Only HTTP and HTTPS URLs are supported.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/endpoint/aliyun/ai?id=76401125000">https://example.com/endpoint/aliyun/ai?id=76401125000</a>***</p>
         */
        public Builder notifyUrl(String notifyUrl) {
            this.putQueryParameter("NotifyUrl", notifyUrl);
            this.notifyUrl = notifyUrl;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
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
         * <p>The additional request parameters, which are represented as a JSON string. Example: <code>{&quot;needAsrData&quot;:true, &quot;needOcrData&quot;:false}</code>. Field descriptions:</p>
         * <ul>
         * <li><p>needAsrData: a Boolean value that specifies whether to include the original automatic speech recognition (ASR) result in the analysis result. Default value: false. Valid values: true.</p>
         * </li>
         * <li><p>needOcrData: a Boolean value that specifies whether to include the original optical character recognition (OCR) result in the analysis result. Default value: false. Valid values: true.</p>
         * </li>
         * <li><p>needMetaData: a Boolean value that specifies whether to include metadata in the analysis result. Default value: false. Valid values: true.</p>
         * </li>
         * <li><p>nlpParams: a JSON object that specifies the input parameters of the natural language processing (NLP) operator. Default value: empty (the NLP operator is not used). For more information, see the supplementary description of request parameters.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;needAsrData&quot;:true, &quot;needOcrData&quot;:false, &quot;nlpParams&quot;:{&quot;sourceLanguage&quot;:&quot;cn&quot;}}</p>
         */
        public Builder params(String params) {
            this.putQueryParameter("Params", params);
            this.params = params;
            return this;
        }

        /**
         * <p>The ID of the MPS queue, which is used to differentiate business scenarios and bind message notifications. You can obtain the ID by choosing <strong>MPS Console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queues</strong>. You can leave this parameter empty or set it to a space to use the default MPS queue. The default concurrency of the default MPS queue is 10. To increase the concurrency, submit a <a href="https://ia.aliyun.com/home?channel=ticket&mark=console-home">ticket</a>.</p>
         * <blockquote>
         * <p>MPS queues can only be created in the background. For related query and update operations, see <a href="https://help.aliyun.com/document_detail/188374.html">Update an MPS queue</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pipelineId(String pipelineId) {
            this.putQueryParameter("PipelineId", pipelineId);
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * <p>The priority of the job in its corresponding MPS queue. Valid values: 0 to 9. A value of 0 indicates the highest priority, and a value of 9 indicates the lowest priority. Default value: 5.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder priority(String priority) {
            this.putQueryParameter("Priority", priority);
            this.priority = priority;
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
         * <p>The ID of the template, which is used to specify the analysis algorithm. Related operations: see <a href="https://help.aliyun.com/document_detail/602910.html">Add a template</a>, <a href="https://help.aliyun.com/document_detail/187770.html">Query templates</a>, <a href="https://help.aliyun.com/document_detail/187776.html">Update a template</a>, and <a href="https://help.aliyun.com/document_detail/187775.html">Delete a template</a>.</p>
         * <p>You can also use public templates:</p>
         * <ul>
         * <li>NLP analysis: public-nlp</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>39f8e0bc005e4f309379701645f4****</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The title of the video. The title supports Chinese characters, English letters, digits, and hyphens (-). It cannot start with a special character and cannot exceed 256 bytes in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-title-****</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>The custom data that is passed through in the callback notification. The data cannot exceed 1 KB in length.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;value&quot;}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public SubmitSmarttagJobRequest build() {
            return new SubmitSmarttagJobRequest(this);
        } 

    } 

}
