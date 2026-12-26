// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
 *
 * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
 */
public class PreviewAiModelSourceModelEndpointsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private PreviewAiModelSourceModelEndpointsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PreviewAiModelSourceModelEndpointsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(PreviewAiModelSourceModelEndpointsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The preview results. Previewing does not modify model cards or publish APIs.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The description of the request processing result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>01234567-89AB-4CDE-8F01-23456789ABCD</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public PreviewAiModelSourceModelEndpointsResponseBody build() {
            return new PreviewAiModelSourceModelEndpointsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class Added extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Added(Builder builder) {
            this.convertTo = builder.convertTo;
            this.path = builder.path;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Added create() {
            return builder().build();
        }

        /**
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String convertTo; 
            private String path; 
            private String type; 

            private Builder() {
            } 

            private Builder(Added model) {
                this.convertTo = model.convertTo;
                this.path = model.path;
                this.type = model.type;
            } 

            /**
             * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The request path added relative to the current declaration of the model card.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/messages</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The client-facing protocol type of the added endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>AnthropicCompatible</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Added build() {
                return new Added(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class AvailablePaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AvailablePaths(Builder builder) {
            this.convertTo = builder.convertTo;
            this.path = builder.path;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AvailablePaths create() {
            return builder().build();
        }

        /**
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String convertTo; 
            private String path; 
            private String type; 

            private Builder() {
            } 

            private Builder(AvailablePaths model) {
                this.convertTo = model.convertTo;
                this.path = model.path;
                this.type = model.type;
            } 

            /**
             * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The request path supported by the current model and connection.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/messages</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The protocol type used by the client when calling this endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>AnthropicCompatible</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AvailablePaths build() {
                return new AvailablePaths(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class References extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiId")
        private String apiId;

        @com.aliyun.core.annotation.NameInMap("logicalModelId")
        private String logicalModelId;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("objectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("objectType")
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("routeId")
        private String routeId;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        private References(Builder builder) {
            this.apiId = builder.apiId;
            this.logicalModelId = builder.logicalModelId;
            this.modelCardId = builder.modelCardId;
            this.objectId = builder.objectId;
            this.objectType = builder.objectType;
            this.role = builder.role;
            this.routeId = builder.routeId;
            this.serviceId = builder.serviceId;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static References create() {
            return builder().build();
        }

        /**
         * @return apiId
         */
        public String getApiId() {
            return this.apiId;
        }

        /**
         * @return logicalModelId
         */
        public String getLogicalModelId() {
            return this.logicalModelId;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return routeId
         */
        public String getRouteId() {
            return this.routeId;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private String apiId; 
            private String logicalModelId; 
            private String modelCardId; 
            private String objectId; 
            private String objectType; 
            private String role; 
            private String routeId; 
            private String serviceId; 
            private String state; 

            private Builder() {
            } 

            private Builder(References model) {
                this.apiId = model.apiId;
                this.logicalModelId = model.logicalModelId;
                this.modelCardId = model.modelCardId;
                this.objectId = model.objectId;
                this.objectType = model.objectType;
                this.role = model.role;
                this.routeId = model.routeId;
                this.serviceId = model.serviceId;
                this.state = model.state;
            } 

            /**
             * <p>The ID of the API that references this model card.</p>
             * 
             * <strong>example:</strong>
             * <p>api-d00000000000000000000</p>
             */
            public Builder apiId(String apiId) {
                this.apiId = apiId;
                return this;
            }

            /**
             * <p>The ID of the logical model that references this model card.</p>
             * 
             * <strong>example:</strong>
             * <p>vm-d00000000000000000000</p>
             */
            public Builder logicalModelId(String logicalModelId) {
                this.logicalModelId = logicalModelId;
                return this;
            }

            /**
             * <p>The ID of the referenced model card from the model source.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The ID of the referenced object. When objectType is LogicalModel, the value is the logical model ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vm-d00000000000000000000</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The object type used to locate new LogicalModel references. Omitted for legacy API references.</p>
             * 
             * <strong>example:</strong>
             * <p>LogicalModel</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>The role of the model card in the reference. SelectedModel indicates a directly selected model, Target indicates the target of a logical model, Fallback indicates a fallback model, and Service indicates a service reference.</p>
             * 
             * <strong>example:</strong>
             * <p>Target</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The ID of the publish route entry for the published routing that references this model card.</p>
             * 
             * <strong>example:</strong>
             * <p>route-d00000000000000000000</p>
             */
            public Builder routeId(String routeId) {
                this.routeId = routeId;
                return this;
            }

            /**
             * <p>The ID of the corresponding service when the model is referenced through a service.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-d00000000000000000000</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The configuration state of the reference. Draft indicates a draft state, and Published indicates a published state.</p>
             * 
             * <strong>example:</strong>
             * <p>Published</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public References build() {
                return new References(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class Removed extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("convertTo")
        private String convertTo;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Removed(Builder builder) {
            this.convertTo = builder.convertTo;
            this.path = builder.path;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Removed create() {
            return builder().build();
        }

        /**
         * @return convertTo
         */
        public String getConvertTo() {
            return this.convertTo;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String convertTo; 
            private String path; 
            private String type; 

            private Builder() {
            } 

            private Builder(Removed model) {
                this.convertTo = model.convertTo;
                this.path = model.path;
                this.type = model.type;
            } 

            /**
             * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/chat/completions</p>
             */
            public Builder convertTo(String convertTo) {
                this.convertTo = convertTo;
                return this;
            }

            /**
             * <p>The request path declared in the model card that is no longer available.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/messages</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The client protocol type originally used by the endpoint that is no longer available.</p>
             * 
             * <strong>example:</strong>
             * <p>AnthropicCompatible</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Removed build() {
                return new Removed(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("added")
        private java.util.List<Added> added;

        @com.aliyun.core.annotation.NameInMap("availablePaths")
        private java.util.List<AvailablePaths> availablePaths;

        @com.aliyun.core.annotation.NameInMap("endpointBasis")
        private String endpointBasis;

        @com.aliyun.core.annotation.NameInMap("endpointSchemaVersion")
        private Integer endpointSchemaVersion;

        @com.aliyun.core.annotation.NameInMap("messagesMode")
        private String messagesMode;

        @com.aliyun.core.annotation.NameInMap("messagesModeChanged")
        private Boolean messagesModeChanged;

        @com.aliyun.core.annotation.NameInMap("messagesReason")
        private String messagesReason;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("references")
        private java.util.List<References> references;

        @com.aliyun.core.annotation.NameInMap("removed")
        private java.util.List<Removed> removed;

        @com.aliyun.core.annotation.NameInMap("version")
        private Long version;

        private Items(Builder builder) {
            this.added = builder.added;
            this.availablePaths = builder.availablePaths;
            this.endpointBasis = builder.endpointBasis;
            this.endpointSchemaVersion = builder.endpointSchemaVersion;
            this.messagesMode = builder.messagesMode;
            this.messagesModeChanged = builder.messagesModeChanged;
            this.messagesReason = builder.messagesReason;
            this.modelCardId = builder.modelCardId;
            this.modelName = builder.modelName;
            this.references = builder.references;
            this.removed = builder.removed;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return added
         */
        public java.util.List<Added> getAdded() {
            return this.added;
        }

        /**
         * @return availablePaths
         */
        public java.util.List<AvailablePaths> getAvailablePaths() {
            return this.availablePaths;
        }

        /**
         * @return endpointBasis
         */
        public String getEndpointBasis() {
            return this.endpointBasis;
        }

        /**
         * @return endpointSchemaVersion
         */
        public Integer getEndpointSchemaVersion() {
            return this.endpointSchemaVersion;
        }

        /**
         * @return messagesMode
         */
        public String getMessagesMode() {
            return this.messagesMode;
        }

        /**
         * @return messagesModeChanged
         */
        public Boolean getMessagesModeChanged() {
            return this.messagesModeChanged;
        }

        /**
         * @return messagesReason
         */
        public String getMessagesReason() {
            return this.messagesReason;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return references
         */
        public java.util.List<References> getReferences() {
            return this.references;
        }

        /**
         * @return removed
         */
        public java.util.List<Removed> getRemoved() {
            return this.removed;
        }

        /**
         * @return version
         */
        public Long getVersion() {
            return this.version;
        }

        public static final class Builder {
            private java.util.List<Added> added; 
            private java.util.List<AvailablePaths> availablePaths; 
            private String endpointBasis; 
            private Integer endpointSchemaVersion; 
            private String messagesMode; 
            private Boolean messagesModeChanged; 
            private String messagesReason; 
            private String modelCardId; 
            private String modelName; 
            private java.util.List<References> references; 
            private java.util.List<Removed> removed; 
            private Long version; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.added = model.added;
                this.availablePaths = model.availablePaths;
                this.endpointBasis = model.endpointBasis;
                this.endpointSchemaVersion = model.endpointSchemaVersion;
                this.messagesMode = model.messagesMode;
                this.messagesModeChanged = model.messagesModeChanged;
                this.messagesReason = model.messagesReason;
                this.modelCardId = model.modelCardId;
                this.modelName = model.modelName;
                this.references = model.references;
                this.removed = model.removed;
                this.version = model.version;
            } 

            /**
             * <p>The candidate endpoints added compared to the current model card.</p>
             */
            public Builder added(java.util.List<Added> added) {
                this.added = added;
                return this;
            }

            /**
             * <p>The candidate endpoints available for the current model and connection. Only converted endpoints include convertTo.</p>
             */
            public Builder availablePaths(java.util.List<AvailablePaths> availablePaths) {
                this.availablePaths = availablePaths;
                return this;
            }

            /**
             * <p>The basis for capability confirmation after binding the model source. Pass expectedEndpointBasis as is when saving the new declaration. Re-preview if it expires.</p>
             * 
             * <strong>example:</strong>
             * <p>c3a9ef417bd28e6081f502db7a3649eaf2b804cd93a16f7e48d5b03cb7926ef1</p>
             */
            public Builder endpointBasis(String endpointBasis) {
                this.endpointBasis = endpointBasis;
                return this;
            }

            /**
             * <p>The endpoint declaration version generated during preview. Version 2 distinguishes between native and converted calls.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder endpointSchemaVersion(Integer endpointSchemaVersion) {
                this.endpointSchemaVersion = endpointSchemaVersion;
                return this;
            }

            /**
             * <p>The invocation mode for Messages. native indicates native mode, and convert indicates conversion mode. Omitted when unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>convert</p>
             */
            public Builder messagesMode(String messagesMode) {
                this.messagesMode = messagesMode;
                return this;
            }

            /**
             * <p>Indicates whether a declaration version upgrade or invocation mode change occurred when both the old and new declarations include Messages.</p>
             */
            public Builder messagesModeChanged(Boolean messagesModeChanged) {
                this.messagesModeChanged = messagesModeChanged;
                return this;
            }

            /**
             * <p>The reason why Messages is unavailable or connection information is pending confirmation.</p>
             * 
             * <strong>example:</strong>
             * <p>messages_binding_unconfirmed</p>
             */
            public Builder messagesReason(String messagesReason) {
                this.messagesReason = messagesReason;
                return this;
            }

            /**
             * <p>The ID of the existing model card. Omitted when previewing by model name.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>doubao-seed-2-1-lite-260915</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The API routes that reference this model card and their statuses, used to confirm the impact of changes.</p>
             */
            public Builder references(java.util.List<References> references) {
                this.references = references;
                return this;
            }

            /**
             * <p>The endpoints declared in the current model card that are no longer available.</p>
             */
            public Builder removed(java.util.List<Removed> removed) {
                this.removed = removed;
                return this;
            }

            /**
             * <p>The version number of the existing model card during preview. Used for concurrency validation during updates.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder version(Long version) {
                this.version = version;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewAiModelSourceModelEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewAiModelSourceModelEndpointsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("draft")
        private Boolean draft;

        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<Items> items;

        private Data(Builder builder) {
            this.draft = builder.draft;
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return draft
         */
        public Boolean getDraft() {
            return this.draft;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        public static final class Builder {
            private Boolean draft; 
            private java.util.List<Items> items; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.draft = model.draft;
                this.items = model.items;
            } 

            /**
             * <p>Indicates whether this is a draft preview. Draft results are for display only. Re-preview after binding the model source.</p>
             */
            public Builder draft(Boolean draft) {
                this.draft = draft;
                return this;
            }

            /**
             * <p>The model endpoint preview results returned in the order of the request.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
