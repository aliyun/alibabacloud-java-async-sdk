// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link TriggerSophonPlaybookRequest} extends {@link RequestModel}
 *
 * <p>TriggerSophonPlaybookRequest</p>
 */
public class TriggerSophonPlaybookRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommandName")
    private String commandName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InputParams")
    @com.aliyun.core.annotation.Validation(required = true)
    private String inputParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SophonTaskId")
    private String sophonTaskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TriggerType")
    private String triggerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private TriggerSophonPlaybookRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.commandName = builder.commandName;
        this.inputParams = builder.inputParams;
        this.sophonTaskId = builder.sophonTaskId;
        this.triggerType = builder.triggerType;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TriggerSophonPlaybookRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return commandName
     */
    public String getCommandName() {
        return this.commandName;
    }

    /**
     * @return inputParams
     */
    public String getInputParams() {
        return this.inputParams;
    }

    /**
     * @return sophonTaskId
     */
    public String getSophonTaskId() {
        return this.sophonTaskId;
    }

    /**
     * @return triggerType
     */
    public String getTriggerType() {
        return this.triggerType;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<TriggerSophonPlaybookRequest, Builder> {
        private String clientToken; 
        private String commandName; 
        private String inputParams; 
        private String sophonTaskId; 
        private String triggerType; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(TriggerSophonPlaybookRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.commandName = request.commandName;
            this.inputParams = request.inputParams;
            this.sophonTaskId = request.sophonTaskId;
            this.triggerType = request.triggerType;
            this.uuid = request.uuid;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The name of the command to trigger.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeSophonCommands~~">DescribeSophonCommands</a> operation to obtain the value of this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>waf_process_command</p>
         */
        public Builder commandName(String commandName) {
            this.putQueryParameter("CommandName", commandName);
            this.commandName = commandName;
            return this;
        }

        /**
         * <p>The input parameters for triggering the command or playbook.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;param1&quot;: &quot;xx.xx.xx.xx&quot;,
         *     &quot;param2&quot;: &quot;7d&quot;
         * }</p>
         */
        public Builder inputParams(String inputParams) {
            this.putQueryParameter("InputParams", inputParams);
            this.inputParams = inputParams;
            return this;
        }

        /**
         * <p>The custom ID of the business. If you do not specify this parameter when triggering a playbook, a random ID is generated for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>f916b93e-e814-459f-9662-xxxxxxxxxx</p>
         */
        public Builder sophonTaskId(String sophonTaskId) {
            this.putQueryParameter("SophonTaskId", sophonTaskId);
            this.sophonTaskId = sophonTaskId;
            return this;
        }

        /**
         * <p>The trigger type. Valid values:</p>
         * <ul>
         * <li><strong>command</strong>: Triggers a command task.</li>
         * <li><strong>playbook</strong>: Triggers a playbook task.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>playbook</p>
         */
        public Builder triggerType(String triggerType) {
            this.putQueryParameter("TriggerType", triggerType);
            this.triggerType = triggerType;
            return this;
        }

        /**
         * <p>The UUID of the playbook.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribePlaybooks~~">DescribePlaybooks</a> operation to obtain the value of this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>f916b93e-e814-459f-9662-xxxxxxxxxx</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public TriggerSophonPlaybookRequest build() {
            return new TriggerSophonPlaybookRequest(this);
        } 

    } 

}
