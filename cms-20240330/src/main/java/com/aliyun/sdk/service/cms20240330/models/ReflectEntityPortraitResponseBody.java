// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ReflectEntityPortraitResponseBody} extends {@link TeaModel}
 *
 * <p>ReflectEntityPortraitResponseBody</p>
 */
public class ReflectEntityPortraitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("answer")
    private String answer;

    @com.aliyun.core.annotation.NameInMap("citations")
    private Citations citations;

    @com.aliyun.core.annotation.NameInMap("structuredOutput")
    private java.util.Map<String, ?> structuredOutput;

    @com.aliyun.core.annotation.NameInMap("ungroundedWarning")
    private Boolean ungroundedWarning;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ReflectEntityPortraitResponseBody(Builder builder) {
        this.answer = builder.answer;
        this.citations = builder.citations;
        this.structuredOutput = builder.structuredOutput;
        this.ungroundedWarning = builder.ungroundedWarning;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReflectEntityPortraitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return answer
     */
    public String getAnswer() {
        return this.answer;
    }

    /**
     * @return citations
     */
    public Citations getCitations() {
        return this.citations;
    }

    /**
     * @return structuredOutput
     */
    public java.util.Map<String, ?> getStructuredOutput() {
        return this.structuredOutput;
    }

    /**
     * @return ungroundedWarning
     */
    public Boolean getUngroundedWarning() {
        return this.ungroundedWarning;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String answer; 
        private Citations citations; 
        private java.util.Map<String, ?> structuredOutput; 
        private Boolean ungroundedWarning; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(ReflectEntityPortraitResponseBody model) {
            this.answer = model.answer;
            this.citations = model.citations;
            this.structuredOutput = model.structuredOutput;
            this.ungroundedWarning = model.ungroundedWarning;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The inference answer.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        public Builder answer(String answer) {
            this.answer = answer;
            return this;
        }

        /**
         * <p>The evidence cited in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;memoryIds&quot;:[&quot;mem_01&quot;],&quot;mentalModelIds&quot;:[&quot;infrastructure&quot;],&quot;directiveNames&quot;:[]}</p>
         */
        public Builder citations(Citations citations) {
            this.citations = citations;
            return this;
        }

        /**
         * <p>The structured output parsed according to the JSON Schema. This value is null if no structured output is available.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;summary&quot;:&quot;节点池使用按量付费弹性节点。&quot;}</p>
         */
        public Builder structuredOutput(java.util.Map<String, ?> structuredOutput) {
            this.structuredOutput = structuredOutput;
            return this;
        }

        /**
         * <p>Indicates whether the response lacks supporting evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder ungroundedWarning(Boolean ungroundedWarning) {
            this.ungroundedWarning = ungroundedWarning;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public ReflectEntityPortraitResponseBody build() {
            return new ReflectEntityPortraitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ReflectEntityPortraitResponseBody} extends {@link TeaModel}
     *
     * <p>ReflectEntityPortraitResponseBody</p>
     */
    public static class Citations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("directiveNames")
        private java.util.List<String> directiveNames;

        @com.aliyun.core.annotation.NameInMap("memoryIds")
        private java.util.List<String> memoryIds;

        @com.aliyun.core.annotation.NameInMap("mentalModelIds")
        private java.util.List<String> mentalModelIds;

        private Citations(Builder builder) {
            this.directiveNames = builder.directiveNames;
            this.memoryIds = builder.memoryIds;
            this.mentalModelIds = builder.mentalModelIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Citations create() {
            return builder().build();
        }

        /**
         * @return directiveNames
         */
        public java.util.List<String> getDirectiveNames() {
            return this.directiveNames;
        }

        /**
         * @return memoryIds
         */
        public java.util.List<String> getMemoryIds() {
            return this.memoryIds;
        }

        /**
         * @return mentalModelIds
         */
        public java.util.List<String> getMentalModelIds() {
            return this.mentalModelIds;
        }

        public static final class Builder {
            private java.util.List<String> directiveNames; 
            private java.util.List<String> memoryIds; 
            private java.util.List<String> mentalModelIds; 

            private Builder() {
            } 

            private Builder(Citations model) {
                this.directiveNames = model.directiveNames;
                this.memoryIds = model.memoryIds;
                this.mentalModelIds = model.mentalModelIds;
            } 

            /**
             * <p>The instructions cited in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;prefer-spot&quot;]</p>
             */
            public Builder directiveNames(java.util.List<String> directiveNames) {
                this.directiveNames = directiveNames;
                return this;
            }

            /**
             * <p>The IDs of the cited facts.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;mem_01&quot;]</p>
             */
            public Builder memoryIds(java.util.List<String> memoryIds) {
                this.memoryIds = memoryIds;
                return this;
            }

            /**
             * <p>The IDs of the cited portraits.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;infrastructure&quot;]</p>
             */
            public Builder mentalModelIds(java.util.List<String> mentalModelIds) {
                this.mentalModelIds = mentalModelIds;
                return this;
            }

            public Citations build() {
                return new Citations(this);
            } 

        } 

    }
}
