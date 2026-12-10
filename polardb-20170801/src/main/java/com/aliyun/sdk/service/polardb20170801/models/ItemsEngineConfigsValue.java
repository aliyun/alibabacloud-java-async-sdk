// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link ItemsEngineConfigsValue} extends {@link TeaModel}
 *
 * <p>ItemsEngineConfigsValue</p>
 */
public class ItemsEngineConfigsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CommandPreview")
    private String commandPreview;

    @com.aliyun.core.annotation.NameInMap("DirectCommand")
    private String directCommand;

    @com.aliyun.core.annotation.NameInMap("ModelParams")
    private java.util.Map<String, ?> modelParams;

    private ItemsEngineConfigsValue(Builder builder) {
        this.commandPreview = builder.commandPreview;
        this.directCommand = builder.directCommand;
        this.modelParams = builder.modelParams;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ItemsEngineConfigsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return commandPreview
     */
    public String getCommandPreview() {
        return this.commandPreview;
    }

    /**
     * @return directCommand
     */
    public String getDirectCommand() {
        return this.directCommand;
    }

    /**
     * @return modelParams
     */
    public java.util.Map<String, ?> getModelParams() {
        return this.modelParams;
    }

    public static final class Builder {
        private String commandPreview; 
        private String directCommand; 
        private java.util.Map<String, ?> modelParams; 

        private Builder() {
        } 

        private Builder(ItemsEngineConfigsValue model) {
            this.commandPreview = model.commandPreview;
            this.directCommand = model.directCommand;
            this.modelParams = model.modelParams;
        } 

        /**
         * <p>The preview of the complete startup command generated for the current model based on the selected specification and inference engine. This is for display purposes only. DirectCommand is submitted only when the user explicitly overrides the command.</p>
         * 
         * <strong>example:</strong>
         * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
         */
        public Builder commandPreview(String commandPreview) {
            this.commandPreview = commandPreview;
            return this;
        }

        /**
         * <p>The explicitly overridden model startup command. This parameter is empty if not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
         */
        public Builder directCommand(String directCommand) {
            this.directCommand = directCommand;
            return this;
        }

        /**
         * <p>The default model parameters for the inference engine. The case of business keys and the value types of nested JSON are preserved.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;--max-model-len&quot;:32768}</p>
         */
        public Builder modelParams(java.util.Map<String, ?> modelParams) {
            this.modelParams = modelParams;
            return this;
        }

        public ItemsEngineConfigsValue build() {
            return new ItemsEngineConfigsValue(this);
        } 

    } 

}
