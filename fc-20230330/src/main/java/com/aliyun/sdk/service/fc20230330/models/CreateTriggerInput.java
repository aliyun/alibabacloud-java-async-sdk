// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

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
 * {@link CreateTriggerInput} extends {@link TeaModel}
 *
 * <p>CreateTriggerInput</p>
 */
public class CreateTriggerInput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String description;

    @com.aliyun.core.annotation.NameInMap("invocationRole")
    @com.aliyun.core.annotation.Validation(maxLength = 300)
    private String invocationRole;

    @com.aliyun.core.annotation.NameInMap("qualifier")
    private String qualifier;

    @com.aliyun.core.annotation.NameInMap("sourceArn")
    @com.aliyun.core.annotation.Validation(maxLength = 300, minLength = 1)
    private String sourceArn;

    @com.aliyun.core.annotation.NameInMap("triggerConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private String triggerConfig;

    @com.aliyun.core.annotation.NameInMap("triggerName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String triggerName;

    @com.aliyun.core.annotation.NameInMap("triggerType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String triggerType;

    private CreateTriggerInput(Builder builder) {
        this.description = builder.description;
        this.invocationRole = builder.invocationRole;
        this.qualifier = builder.qualifier;
        this.sourceArn = builder.sourceArn;
        this.triggerConfig = builder.triggerConfig;
        this.triggerName = builder.triggerName;
        this.triggerType = builder.triggerType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTriggerInput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return invocationRole
     */
    public String getInvocationRole() {
        return this.invocationRole;
    }

    /**
     * @return qualifier
     */
    public String getQualifier() {
        return this.qualifier;
    }

    /**
     * @return sourceArn
     */
    public String getSourceArn() {
        return this.sourceArn;
    }

    /**
     * @return triggerConfig
     */
    public String getTriggerConfig() {
        return this.triggerConfig;
    }

    /**
     * @return triggerName
     */
    public String getTriggerName() {
        return this.triggerName;
    }

    /**
     * @return triggerType
     */
    public String getTriggerType() {
        return this.triggerType;
    }

    public static final class Builder {
        private String description; 
        private String invocationRole; 
        private String qualifier; 
        private String sourceArn; 
        private String triggerConfig; 
        private String triggerName; 
        private String triggerType; 

        private Builder() {
        } 

        private Builder(CreateTriggerInput model) {
            this.description = model.description;
            this.invocationRole = model.invocationRole;
            this.qualifier = model.qualifier;
            this.sourceArn = model.sourceArn;
            this.triggerConfig = model.triggerConfig;
            this.triggerName = model.triggerName;
            this.triggerType = model.triggerType;
        } 

        /**
         * <p>The description of the trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>trigger for test</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The role required for an event source, such as OSS, to invoke the function.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890:role/fc-test</p>
         */
        public Builder invocationRole(String invocationRole) {
            this.invocationRole = invocationRole;
            return this;
        }

        /**
         * <p>The version or alias of the function.</p>
         * 
         * <strong>example:</strong>
         * <p>LATEST</p>
         */
        public Builder qualifier(String qualifier) {
            this.qualifier = qualifier;
            return this;
        }

        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the event source for the trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:cn-shanghai:12345:mybucket</p>
         */
        public Builder sourceArn(String sourceArn) {
            this.sourceArn = sourceArn;
            return this;
        }

        /**
         * <p>The trigger configuration. The configuration varies based on the trigger type. For specific formats, refer to the following data structures:</p>
         * <ul>
         * <li>OSS trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766465.html">OSSTriggerConfig</a>.</li>
         * <li>Log Service trigger: Refer to SLSTriggerConfig.</li>
         * <li>Time trigger: Refer to <a href="https://help.aliyun.com/document_detail/2754638.html">TimerTriggerConfig</a>.</li>
         * <li>HTTP trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766461.html">HTTPTriggerConfig</a>.</li>
         * <li>Tablestore trigger: You only need to specify the complete <strong>SourceArn</strong> parameter. No additional configuration is required. Set this parameter to an empty JSON object {}.</li>
         * <li>CDN event trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766462.html">CDNTriggerConfig</a>.</li>
         * <li>MNS topic trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766464.html">MNSTopicTriggerConfig</a>.</li>
         * <li>EventBridge trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766447.html">EventBridgeTriggerConfig</a>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;events&quot;:[&quot;oss:ObjectCreated:*&quot;],&quot;filter&quot;:{&quot;key&quot;:{&quot;prefix&quot;:&quot;/prefix&quot;,&quot;suffix&quot;:&quot;.zip&quot;}}}</p>
         */
        public Builder triggerConfig(String triggerConfig) {
            this.triggerConfig = triggerConfig;
            return this;
        }

        /**
         * <p>The name of the trigger. The name can contain only letters, digits, underscores (_), and hyphens (-). It cannot start with a digit or a hyphen (-) and must be 1 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss_create_object_demo</p>
         */
        public Builder triggerName(String triggerName) {
            this.triggerName = triggerName;
            return this;
        }

        /**
         * <p>The type of the trigger. Valid values:</p>
         * <ul>
         * <li><strong>oss</strong>: OSS trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513613.html">OSS trigger overview</a>.</li>
         * <li><strong>log</strong>: Log Service trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513638.html">Log Service trigger overview</a>.</li>
         * <li><strong>timer</strong>: Time trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513611.html">Time trigger overview</a>.</li>
         * <li><strong>http</strong>: HTTP trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513634.html">HTTP trigger overview</a>.</li>
         * <li><strong>tablestore</strong>: Tablestore trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513640.html">Tablestore trigger overview</a>.</li>
         * <li><strong>cdn_events</strong>: CDN event trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513636.html">CDN event trigger overview</a>.</li>
         * <li><strong>mns_topic</strong>: MNS topic trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513641.html">MNS topic trigger overview</a>.</li>
         * <li><strong>eventbridge</strong>: EventBridge trigger.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        public Builder triggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }

        public CreateTriggerInput build() {
            return new CreateTriggerInput(this);
        } 

    } 

}
