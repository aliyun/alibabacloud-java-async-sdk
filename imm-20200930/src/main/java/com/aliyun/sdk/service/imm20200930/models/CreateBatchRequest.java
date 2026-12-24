// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link CreateBatchRequest} extends {@link RequestModel}
 *
 * <p>CreateBatchRequest</p>
 */
public class CreateBatchRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Actions")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Actions> actions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Input input;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Notification")
    private Notification notification;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ServiceRole")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceRole;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.Map<String, ?> tags;

    private CreateBatchRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.actions = builder.actions;
        this.input = builder.input;
        this.notification = builder.notification;
        this.projectName = builder.projectName;
        this.serviceRole = builder.serviceRole;
        this.tags = builder.tags;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateBatchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return actions
     */
    public java.util.List<Actions> getActions() {
        return this.actions;
    }

    /**
     * @return input
     */
    public Input getInput() {
        return this.input;
    }

    /**
     * @return notification
     */
    public Notification getNotification() {
        return this.notification;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return serviceRole
     */
    public String getServiceRole() {
        return this.serviceRole;
    }

    /**
     * @return tags
     */
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public static final class Builder extends Request.Builder<CreateBatchRequest, Builder> {
        private String regionId; 
        private java.util.List<Actions> actions; 
        private Input input; 
        private Notification notification; 
        private String projectName; 
        private String serviceRole; 
        private java.util.Map<String, ?> tags; 

        private Builder() {
            super();
        } 

        private Builder(CreateBatchRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.actions = request.actions;
            this.input = request.input;
            this.notification = request.notification;
            this.projectName = request.projectName;
            this.serviceRole = request.serviceRole;
            this.tags = request.tags;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of processing templates.</p>
         * <p>This parameter is required.</p>
         */
        public Builder actions(java.util.List<Actions> actions) {
            String actionsShrink = shrink(actions, "Actions", "json");
            this.putBodyParameter("Actions", actionsShrink);
            this.actions = actions;
            return this;
        }

        /**
         * <p>The input datasource config.</p>
         * <p>This parameter is required.</p>
         */
        public Builder input(Input input) {
            String inputShrink = shrink(input, "Input", "json");
            this.putBodyParameter("Input", inputShrink);
            this.input = input;
            return this;
        }

        /**
         * <p>The notification recipient. Multiple message middleware services are supported. For details about the asynchronous notification message format, select one of the following methods to accept messages. The usage methods are as follows:</p>
         * <p>Activate and integrate the EventBridge event bus service in the same region as Intelligent Media Management (IMM) to obtain node information notifications promptly. For more information, see IMM events.
         * Activate Message Service (MNS) in the same region as IMM and configure a subscribe relationship.</p>
         */
        public Builder notification(Notification notification) {
            String notificationShrink = shrink(notification, "Notification", "json");
            this.putBodyParameter("Notification", notificationShrink);
            this.notification = notification;
            return this;
        }

        /**
         * <p>The name of the project. For information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder projectName(String projectName) {
            this.putBodyParameter("ProjectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The service role that grants IMM the permissions to access other cloud resources, such as OSS. Default value: AliyunIMMBatchTriggerRole.</p>
         * <p>To use a custom service role, you can create a standard service role in the Resource Access Management (RAM) console and grant permissions to the role. For more information, see <a href="https://help.aliyun.com/document_detail/116800.html">Create a standard service role</a> and <a href="https://help.aliyun.com/document_detail/116147.html">Grant permissions to the role</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunIMMBatchTriggerRole</p>
         */
        public Builder serviceRole(String serviceRole) {
            this.putBodyParameter("ServiceRole", serviceRole);
            this.serviceRole = serviceRole;
            return this;
        }

        /**
         * <p>The custom tags used to search and filter asynchronous tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;: &quot;val&quot;}</p>
         */
        public Builder tags(java.util.Map<String, ?> tags) {
            String tagsShrink = shrink(tags, "Tags", "json");
            this.putBodyParameter("Tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        @Override
        public CreateBatchRequest build() {
            return new CreateBatchRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateBatchRequest} extends {@link TeaModel}
     *
     * <p>CreateBatchRequest</p>
     */
    public static class Actions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FastFailPolicy")
        private FastFailPolicy fastFailPolicy;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Parameters")
        private java.util.List<String> parameters;

        private Actions(Builder builder) {
            this.fastFailPolicy = builder.fastFailPolicy;
            this.name = builder.name;
            this.parameters = builder.parameters;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Actions create() {
            return builder().build();
        }

        /**
         * @return fastFailPolicy
         */
        public FastFailPolicy getFastFailPolicy() {
            return this.fastFailPolicy;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return parameters
         */
        public java.util.List<String> getParameters() {
            return this.parameters;
        }

        public static final class Builder {
            private FastFailPolicy fastFailPolicy; 
            private String name; 
            private java.util.List<String> parameters; 

            private Builder() {
            } 

            private Builder(Actions model) {
                this.fastFailPolicy = model.fastFailPolicy;
                this.name = model.name;
                this.parameters = model.parameters;
            } 

            /**
             * <p>The configuration of the fast-fail execution policy.</p>
             */
            public Builder fastFailPolicy(FastFailPolicy fastFailPolicy) {
                this.fastFailPolicy = fastFailPolicy;
                return this;
            }

            /**
             * <p>The name of the template.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>doc/convert</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of template parameters.</p>
             */
            public Builder parameters(java.util.List<String> parameters) {
                this.parameters = parameters;
                return this;
            }

            public Actions build() {
                return new Actions(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateBatchRequest} extends {@link TeaModel}
     *
     * <p>CreateBatchRequest</p>
     */
    public static class Notification extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MNS")
        private MNS MNS;

        private Notification(Builder builder) {
            this.MNS = builder.MNS;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Notification create() {
            return builder().build();
        }

        /**
         * @return MNS
         */
        public MNS getMNS() {
            return this.MNS;
        }

        public static final class Builder {
            private MNS MNS; 

            private Builder() {
            } 

            private Builder(Notification model) {
                this.MNS = model.MNS;
            } 

            /**
             * <p>The MNS notification parameter object.</p>
             */
            public Builder MNS(MNS MNS) {
                this.MNS = MNS;
                return this;
            }

            public Notification build() {
                return new Notification(this);
            } 

        } 

    }
}
