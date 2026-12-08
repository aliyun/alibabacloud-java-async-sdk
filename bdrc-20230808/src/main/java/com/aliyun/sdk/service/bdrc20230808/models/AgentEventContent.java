// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link AgentEventContent} extends {@link TeaModel}
 *
 * <p>AgentEventContent</p>
 */
public class AgentEventContent extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Text")
    private String text;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private AgentEventContent(Builder builder) {
        this.text = builder.text;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AgentEventContent create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return text
     */
    public String getText() {
        return this.text;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String text; 
        private String type; 

        private Builder() {
        } 

        private Builder(AgentEventContent model) {
            this.text = model.text;
            this.type = model.type;
        } 

        /**
         * <p>The content text.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello!</p>
         */
        public Builder text(String text) {
            this.text = text;
            return this;
        }

        /**
         * <p>The content type.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public AgentEventContent build() {
            return new AgentEventContent(this);
        } 

    } 

}
