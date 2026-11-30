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
 * {@link CreateUdfArtifactResult} extends {@link TeaModel}
 *
 * <p>CreateUdfArtifactResult</p>
 */
public class CreateUdfArtifactResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collidingClasses")
    private java.util.List<UdfClass> collidingClasses;

    @com.aliyun.core.annotation.NameInMap("createSuccess")
    private Boolean createSuccess;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("udfArtifact")
    private UdfArtifact udfArtifact;

    private CreateUdfArtifactResult(Builder builder) {
        this.collidingClasses = builder.collidingClasses;
        this.createSuccess = builder.createSuccess;
        this.message = builder.message;
        this.udfArtifact = builder.udfArtifact;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUdfArtifactResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collidingClasses
     */
    public java.util.List<UdfClass> getCollidingClasses() {
        return this.collidingClasses;
    }

    /**
     * @return createSuccess
     */
    public Boolean getCreateSuccess() {
        return this.createSuccess;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return udfArtifact
     */
    public UdfArtifact getUdfArtifact() {
        return this.udfArtifact;
    }

    public static final class Builder {
        private java.util.List<UdfClass> collidingClasses; 
        private Boolean createSuccess; 
        private String message; 
        private UdfArtifact udfArtifact; 

        private Builder() {
        } 

        private Builder(CreateUdfArtifactResult model) {
            this.collidingClasses = model.collidingClasses;
            this.createSuccess = model.createSuccess;
            this.message = model.message;
            this.udfArtifact = model.udfArtifact;
        } 

        /**
         * <p>All classes in conflict.</p>
         */
        public Builder collidingClasses(java.util.List<UdfClass> collidingClasses) {
            this.collidingClasses = collidingClasses;
            return this;
        }

        /**
         * <p>Indicates whether the JAR file was created.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder createSuccess(Boolean createSuccess) {
            this.createSuccess = createSuccess;
            return this;
        }

        /**
         * <p>The message used to create the JAR file.</p>
         * 
         * <strong>example:</strong>
         * <p>“”</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The JAR file that you created.</p>
         */
        public Builder udfArtifact(UdfArtifact udfArtifact) {
            this.udfArtifact = udfArtifact;
            return this;
        }

        public CreateUdfArtifactResult build() {
            return new CreateUdfArtifactResult(this);
        } 

    } 

}
