// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.iacservice20210806.models;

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
 * {@link TriggerStackRequest} extends {@link RequestModel}
 *
 * <p>TriggerStackRequest</p>
 */
public class TriggerStackRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("stackId")
    private String stackId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("codeVersionId")
    private String codeVersionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("command")
    private String command;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceTriggerId")
    private String sourceTriggerId;

    private TriggerStackRequest(Builder builder) {
        super(builder);
        this.stackId = builder.stackId;
        this.clientToken = builder.clientToken;
        this.codeVersionId = builder.codeVersionId;
        this.command = builder.command;
        this.sourceTriggerId = builder.sourceTriggerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TriggerStackRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return stackId
     */
    public String getStackId() {
        return this.stackId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return codeVersionId
     */
    public String getCodeVersionId() {
        return this.codeVersionId;
    }

    /**
     * @return command
     */
    public String getCommand() {
        return this.command;
    }

    /**
     * @return sourceTriggerId
     */
    public String getSourceTriggerId() {
        return this.sourceTriggerId;
    }

    public static final class Builder extends Request.Builder<TriggerStackRequest, Builder> {
        private String stackId; 
        private String clientToken; 
        private String codeVersionId; 
        private String command; 
        private String sourceTriggerId; 

        private Builder() {
            super();
        } 

        private Builder(TriggerStackRequest request) {
            super(request);
            this.stackId = request.stackId;
            this.clientToken = request.clientToken;
            this.codeVersionId = request.codeVersionId;
            this.command = request.command;
            this.sourceTriggerId = request.sourceTriggerId;
        } 

        /**
         * <p>The ID of the stack on which to perform operations. Use the ID returned when the stack was created.</p>
         * 
         * <strong>example:</strong>
         * <p>stack-as151av2iacootes2k0****</p>
         */
        public Builder stackId(String stackId) {
            this.putPathParameter("stackId", stackId);
            this.stackId = stackId;
            return this;
        }

        /**
         * <p>The idempotency token. This parameter is required. Use a UUID. If a request times out or a response is lost, retry the request with the same token. When the same account calls this operation, successful or failed results are cached for 7 days. Different stacks, different operations, and re-initiated requests must use different tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>a65451293e64979ba7a4b573950217fe</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The code version identifier. When using the IaCService module to generate a plan, specify a published module version. If omitted, the latest version is used. When confirming a specified plan, if a version is passed, it must match the version of the source plan.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        public Builder codeVersionId(String codeVersionId) {
            this.putBodyParameter("codeVersionId", codeVersionId);
            this.codeVersionId = codeVersionId;
            return this;
        }

        /**
         * <p>The operation to perform. If omitted, the stack is refreshed.</p>
         * <ul>
         * <li><code>plan</code>: Generates a change plan.</li>
         * <li><code>apply</code>: Executes changes. To confirm a specified plan, also pass <code>sourceTriggerId</code>. If this parameter is omitted, the original refresh process is used.</li>
         * <li><code>detect</code>: Detects resource status.</li>
         * <li><code>destroy</code>: Generates a destruction plan only. To confirm destruction, call this operation again with <code>apply</code> and pass the trigger ID of the destruction plan to <code>sourceTriggerId</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        public Builder command(String command) {
            this.putBodyParameter("command", command);
            this.command = command;
            return this;
        }

        /**
         * <p>The trigger ID of the source plan. This parameter is used only when <code>command</code> is set to <code>apply</code>. The source plan must be successfully generated by the same account and associated only with the current stack. This parameter is required when confirming a destruction plan. Use the <code>triggerId</code> returned by the source plan. Do not pass an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>event-as151av2iadc5f6c2k0****</p>
         */
        public Builder sourceTriggerId(String sourceTriggerId) {
            this.putBodyParameter("sourceTriggerId", sourceTriggerId);
            this.sourceTriggerId = sourceTriggerId;
            return this;
        }

        @Override
        public TriggerStackRequest build() {
            return new TriggerStackRequest(this);
        } 

    } 

}
