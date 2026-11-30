// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link NodeExecutionContextDTO} extends {@link TeaModel}
 *
 * <p>NodeExecutionContextDTO</p>
 */
public class NodeExecutionContextDTO extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("context")
    private java.util.Map<String, String> context;

    private NodeExecutionContextDTO(Builder builder) {
        this.context = builder.context;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeExecutionContextDTO create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return context
     */
    public java.util.Map<String, String> getContext() {
        return this.context;
    }

    public static final class Builder {
        private java.util.Map<String, String> context; 

        private Builder() {
        } 

        private Builder(NodeExecutionContextDTO model) {
            this.context = model.context;
        } 

        /**
         * <p>The context key-value pairs passed during workflow node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workflowId&quot;:&quot;00112233-4455-4677-8899-aabbccddeeff&quot;,&quot;workflowInstanceId&quot;:&quot;11223344-5566-4788-99aa-bbccddeeff00&quot;,&quot;scheduleTime&quot;:&quot;20261109120000&quot;,&quot;partitionGranularity&quot;:&quot;{&quot;interval&quot;:&quot;1&quot;,&quot;timeUnit&quot;:&quot;MINUTE&quot;}&quot;}</p>
         */
        public Builder context(java.util.Map<String, String> context) {
            this.context = context;
            return this;
        }

        public NodeExecutionContextDTO build() {
            return new NodeExecutionContextDTO(this);
        } 

    } 

}
