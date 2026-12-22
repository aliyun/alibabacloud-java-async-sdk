// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link Script} extends {@link TeaModel}
 *
 * <p>Script</p>
 */
public class Script extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExecutionFailStrategy")
    private String executionFailStrategy;

    @com.aliyun.core.annotation.NameInMap("ExecutionMoment")
    private String executionMoment;

    @com.aliyun.core.annotation.NameInMap("NodeSelector")
    @com.aliyun.core.annotation.Validation(required = true)
    private NodeSelector nodeSelector;

    @com.aliyun.core.annotation.NameInMap("Priority")
    @Deprecated
    private Integer priority;

    @com.aliyun.core.annotation.NameInMap("ScriptArgs")
    private String scriptArgs;

    @com.aliyun.core.annotation.NameInMap("ScriptName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scriptName;

    @com.aliyun.core.annotation.NameInMap("ScriptPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scriptPath;

    private Script(Builder builder) {
        this.executionFailStrategy = builder.executionFailStrategy;
        this.executionMoment = builder.executionMoment;
        this.nodeSelector = builder.nodeSelector;
        this.priority = builder.priority;
        this.scriptArgs = builder.scriptArgs;
        this.scriptName = builder.scriptName;
        this.scriptPath = builder.scriptPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Script create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return executionFailStrategy
     */
    public String getExecutionFailStrategy() {
        return this.executionFailStrategy;
    }

    /**
     * @return executionMoment
     */
    public String getExecutionMoment() {
        return this.executionMoment;
    }

    /**
     * @return nodeSelector
     */
    public NodeSelector getNodeSelector() {
        return this.nodeSelector;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return scriptArgs
     */
    public String getScriptArgs() {
        return this.scriptArgs;
    }

    /**
     * @return scriptName
     */
    public String getScriptName() {
        return this.scriptName;
    }

    /**
     * @return scriptPath
     */
    public String getScriptPath() {
        return this.scriptPath;
    }

    public static final class Builder {
        private String executionFailStrategy; 
        private String executionMoment; 
        private NodeSelector nodeSelector; 
        private Integer priority; 
        private String scriptArgs; 
        private String scriptName; 
        private String scriptPath; 

        private Builder() {
        } 

        private Builder(Script model) {
            this.executionFailStrategy = model.executionFailStrategy;
            this.executionMoment = model.executionMoment;
            this.nodeSelector = model.nodeSelector;
            this.priority = model.priority;
            this.scriptArgs = model.scriptArgs;
            this.scriptName = model.scriptName;
            this.scriptPath = model.scriptPath;
        } 

        /**
         * <p>The execution failure policy. Valid values:</p>
         * <ul>
         * <li>FAILED_CONTINUE: Does not block cluster creation or cluster scaling upon failure.</li>
         * <li>FAILED_BLOCK: Blocks cluster creation or cluster scaling upon failure.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FAILED_CONTINUE</p>
         */
        public Builder executionFailStrategy(String executionFailStrategy) {
            this.executionFailStrategy = executionFailStrategy;
            return this;
        }

        /**
         * <p>The execution timing of the script. Valid values:</p>
         * <ul>
         * <li>BEFORE_INSTALL: Before the application is installed.</li>
         * <li>BEFORE_START: Before the application is started.</li>
         * <li>AFTER_STARTED: After the application is started.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BEFORE_INSTALL</p>
         */
        public Builder executionMoment(String executionMoment) {
            this.executionMoment = executionMoment;
            return this;
        }

        /**
         * <p>The node selector.</p>
         * <p>This parameter is required.</p>
         */
        public Builder nodeSelector(NodeSelector nodeSelector) {
            this.nodeSelector = nodeSelector;
            return this;
        }

        /**
         * <blockquote>
         * <p><strong>[Deprecated]</strong> Scripts are executed in the order in which they are defined.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * <p>The execution parameters of the script. Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>-host 10.0.10.5 -m 30</p>
         */
        public Builder scriptArgs(String scriptArgs) {
            this.scriptArgs = scriptArgs;
            return this;
        }

        /**
         * <p>The name of the script. Required. The name must be 1 to 64 characters in length and must start with a letter or a Chinese character. It cannot start with http:// or https://. It can contain Chinese characters, English letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ScriptName-1</p>
         */
        public Builder scriptName(String scriptName) {
            this.scriptName = scriptName;
            return this;
        }

        /**
         * <p>The OSS path of the script. Required. Must start with oss://.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://bucket1/update_hosts.sh</p>
         */
        public Builder scriptPath(String scriptPath) {
            this.scriptPath = scriptPath;
            return this;
        }

        public Script build() {
            return new Script(this);
        } 

    } 

}
