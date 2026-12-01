// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261127.models;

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
 * {@link ChatResponseBody} extends {@link TeaModel}
 *
 * <p>ChatResponseBody</p>
 */
public class ChatResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("audioFrames")
    private java.util.List<AudioFrames> audioFrames;

    @com.aliyun.core.annotation.NameInMap("communication")
    private Communication communication;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("error")
    private Error error;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private Object errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ChatResponseBody(Builder builder) {
        this.audioFrames = builder.audioFrames;
        this.communication = builder.communication;
        this.data = builder.data;
        this.error = builder.error;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return audioFrames
     */
    public java.util.List<AudioFrames> getAudioFrames() {
        return this.audioFrames;
    }

    /**
     * @return communication
     */
    public Communication getCommunication() {
        return this.communication;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return error
     */
    public Error getError() {
        return this.error;
    }

    /**
     * @return errorCode
     */
    public Object getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<AudioFrames> audioFrames; 
        private Communication communication; 
        private Data data; 
        private Error error; 
        private Object errorCode; 
        private String errorMsg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ChatResponseBody model) {
            this.audioFrames = model.audioFrames;
            this.communication = model.communication;
            this.data = model.data;
            this.error = model.error;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>After HTTP audio output is enabled, the complete JSON can return audio frames in <code>audioFrames</code>. When <code>type</code> is <code>audio</code>, <code>data</code> is Base64 audio data, and <code>last</code> is a Boolean identifier for the final frame. When <code>type</code> is <code>error</code>, it may contain <code>code</code>, <code>requestId</code>, and <code>message</code>. It can be empty or omitted when no audio is present.</p>
         */
        public Builder audioFrames(java.util.List<AudioFrames> audioFrames) {
            this.audioFrames = audioFrames;
            return this;
        }

        /**
         * <p>The information used to associate the response frame with the original business request and session.</p>
         */
        public Builder communication(Communication communication) {
            this.communication = communication;
            return this;
        }

        /**
         * <p>The optional business object. Fields appear based on the actual response. For single-frame HTTP audio responses, the <code>data</code> field may directly be a Base64 string. For the complete polymorphic audio structure, refer to the API description. Clients must not assume that all fixed fields are present.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The optional error object. If it appears, handle it as a failure. During the preparation phase, an error HTTP status code and JSON can be returned. For identified business errors, HTTP 200 can be retained, and an error final frame can be used after the first SSE frame is submitted. Prioritize associating with the HTTP <code>X-Request-Id</code>.</p>
         */
        public Builder error(Error error) {
            this.error = error;
            return this;
        }

        /**
         * <p>The optional string or numeric value. A successful business response may return the number 0. Non-zero or failure codes are treated as errors. The absence of this field does not automatically indicate a failure. You must comprehensively evaluate the error, HTTP status, and stream end frame.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder errorCode(Object errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The description corresponding to the top-level business status code in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The optional business request correlation ID at the top level of the response. The POP request ID is provided by the <code>x-acs-request-id</code> response header.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ChatResponseBody build() {
            return new ChatResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class AudioFrames extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("data")
        private String data;

        @com.aliyun.core.annotation.NameInMap("last")
        private Boolean last;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AudioFrames(Builder builder) {
            this.code = builder.code;
            this.data = builder.data;
            this.last = builder.last;
            this.message = builder.message;
            this.requestId = builder.requestId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AudioFrames create() {
            return builder().build();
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
        public String getData() {
            return this.data;
        }

        /**
         * @return last
         */
        public Boolean getLast() {
            return this.last;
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

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String code; 
            private String data; 
            private Boolean last; 
            private String message; 
            private String requestId; 
            private String type; 

            private Builder() {
            } 

            private Builder(AudioFrames model) {
                this.code = model.code;
                this.data = model.data;
                this.last = model.last;
                this.message = model.message;
                this.requestId = model.requestId;
                this.type = model.type;
            } 

            /**
             * <p>The error code that may be provided when audio processing fails.</p>
             * 
             * <strong>example:</strong>
             * <p>DOWNSTREAM_ERROR</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The Base64 data of the audio frame. The value for the final frame can be an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>SUQz</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>Specifies whether this is the last frame of the current audio stream.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder last(Boolean last) {
                this.last = last;
                return this;
            }

            /**
             * <p>The error description returned based on the actual error when audio processing fails.</p>
             * 
             * <strong>example:</strong>
             * <p>Speech synthesis is temporarily unavailable</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The ID used to associate the audio error with the current business request.</p>
             * 
             * <strong>example:</strong>
             * <p>req-example-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The frame type. <code>audio</code> indicates audio, and <code>error</code> indicates processing failure.</p>
             * 
             * <strong>example:</strong>
             * <p>audio</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AudioFrames build() {
                return new AudioFrames(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class Communication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("responseId")
        private Long responseId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        private String sessionId;

        private Communication(Builder builder) {
            this.requestId = builder.requestId;
            this.responseId = builder.responseId;
            this.sessionId = builder.sessionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Communication create() {
            return builder().build();
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return responseId
         */
        public Long getResponseId() {
            return this.responseId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        public static final class Builder {
            private String requestId; 
            private Long responseId; 
            private String sessionId; 

            private Builder() {
            } 

            private Builder(Communication model) {
                this.requestId = model.requestId;
                this.responseId = model.responseId;
                this.sessionId = model.sessionId;
            } 

            /**
             * <p>The business request ID to which the current response belongs. When returned, it is consistent with <code>communication.requestId</code> in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>req-example-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The optional integer that serves as the business response frame identifier. It can be 0 for gateway multi-frame aggregation. It does not represent a sequence number that can sort all network frames, nor is it a session or request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder responseId(Long responseId) {
                this.responseId = responseId;
                return this;
            }

            /**
             * <p>The customer session ID to which the current response belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>session-example-001</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            public Communication build() {
                return new Communication(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class InputResources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("contentIndex")
        private Integer contentIndex;

        @com.aliyun.core.annotation.NameInMap("fileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private InputResources(Builder builder) {
            this.contentIndex = builder.contentIndex;
            this.fileName = builder.fileName;
            this.resourceId = builder.resourceId;
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputResources create() {
            return builder().build();
        }

        /**
         * @return contentIndex
         */
        public Integer getContentIndex() {
            return this.contentIndex;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private Integer contentIndex; 
            private String fileName; 
            private String resourceId; 
            private String type; 
            private String url; 

            private Builder() {
            } 

            private Builder(InputResources model) {
                this.contentIndex = model.contentIndex;
                this.fileName = model.fileName;
                this.resourceId = model.resourceId;
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The zero-based index, counted according to the original <code>content</code> array, including text blocks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder contentIndex(Integer contentIndex) {
                this.contentIndex = contentIndex;
                return this;
            }

            /**
             * <p>Returned when a file name is available.</p>
             * 
             * <strong>example:</strong>
             * <p>cat.png</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The identifier of the input resource in the current round, used to associate the corresponding resource.</p>
             * 
             * <strong>example:</strong>
             * <p>ws_example_001</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource type corresponding to the original content block.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The accessible URL of the input resource in the current round.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/uploads/cat.png">https://cdn.example.com/uploads/cat.png</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public InputResources build() {
                return new InputResources(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class ExtraInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("inputResources")
        private java.util.List<InputResources> inputResources;

        private ExtraInfo(Builder builder) {
            this.inputResources = builder.inputResources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExtraInfo create() {
            return builder().build();
        }

        /**
         * @return inputResources
         */
        public java.util.List<InputResources> getInputResources() {
            return this.inputResources;
        }

        public static final class Builder {
            private java.util.List<InputResources> inputResources; 

            private Builder() {
            } 

            private Builder(ExtraInfo model) {
                this.inputResources = model.inputResources;
            } 

            /**
             * <p>Returned only when the response provides the processing results of the input resources in the current round.</p>
             */
            public Builder inputResources(java.util.List<InputResources> inputResources) {
                this.inputResources = inputResources;
                return this;
            }

            public ExtraInfo build() {
                return new ExtraInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class MultiLoad extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private Object content;

        @com.aliyun.core.annotation.NameInMap("sourceSeq")
        private String sourceSeq;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private MultiLoad(Builder builder) {
            this.content = builder.content;
            this.sourceSeq = builder.sourceSeq;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MultiLoad create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public Object getContent() {
            return this.content;
        }

        /**
         * @return sourceSeq
         */
        public String getSourceSeq() {
            return this.sourceSeq;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Object content; 
            private String sourceSeq; 
            private String type; 

            private Builder() {
            } 

            private Builder(MultiLoad model) {
                this.content = model.content;
                this.sourceSeq = model.sourceSeq;
                this.type = model.type;
            } 

            /**
             * <p>The optional content. The structure varies with the card type. Image-text cards may contain resources.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;list&quot;:[{&quot;imageUrl&quot;:&quot;<a href="https://images.example.com/cat.png%22%7D%5D%7D">https://images.example.com/cat.png&quot;}]}</a></p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>Associates with the card reference in the body. The same identifier represents the same card.</p>
             * 
             * <strong>example:</strong>
             * <p>image_waterfall_1</p>
             */
            public Builder sourceSeq(String sourceSeq) {
                this.sourceSeq = sourceSeq;
                return this;
            }

            /**
             * <p>Selects the card display component based on the type.</p>
             * 
             * <strong>example:</strong>
             * <p>image_waterfall</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public MultiLoad build() {
                return new MultiLoad(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class MetaData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("barTitle")
        private String barTitle;

        @com.aliyun.core.annotation.NameInMap("content")
        private Object content;

        @com.aliyun.core.annotation.NameInMap("multiLoad")
        private java.util.List<MultiLoad> multiLoad;

        @com.aliyun.core.annotation.NameInMap("sourceSeq")
        private String sourceSeq;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private MetaData(Builder builder) {
            this.barTitle = builder.barTitle;
            this.content = builder.content;
            this.multiLoad = builder.multiLoad;
            this.sourceSeq = builder.sourceSeq;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetaData create() {
            return builder().build();
        }

        /**
         * @return barTitle
         */
        public String getBarTitle() {
            return this.barTitle;
        }

        /**
         * @return content
         */
        public Object getContent() {
            return this.content;
        }

        /**
         * @return multiLoad
         */
        public java.util.List<MultiLoad> getMultiLoad() {
            return this.multiLoad;
        }

        /**
         * @return sourceSeq
         */
        public String getSourceSeq() {
            return this.sourceSeq;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String barTitle; 
            private Object content; 
            private java.util.List<MultiLoad> multiLoad; 
            private String sourceSeq; 
            private String type; 

            private Builder() {
            } 

            private Builder(MetaData model) {
                this.barTitle = model.barTitle;
                this.content = model.content;
                this.multiLoad = model.multiLoad;
                this.sourceSeq = model.sourceSeq;
                this.type = model.type;
            } 

            /**
             * <p>The context title used to display the current process. For the processing status, see the <code>status</code> of the corresponding message.</p>
             * 
             * <strong>example:</strong>
             * <p>Issue analysis</p>
             */
            public Builder barTitle(String barTitle) {
                this.barTitle = barTitle;
                return this;
            }

            /**
             * <p>The data structure varies with the module type. In <code>bar/progress</code>, the thinking process uses <code>body</code>, tools and completion prompts use <code>title</code>, and materials or images retrieved during the process use <code>docs</code> and <code>images</code> respectively. For complete keys and examples, refer to the integration guide.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;body&quot;:&quot;Analyzing the issue&quot;,&quot;status&quot;:&quot;processing&quot;}</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The list of structured content associated with the body, such as image-text cards, returned by message type.</p>
             */
            public Builder multiLoad(java.util.List<MultiLoad> multiLoad) {
                this.multiLoad = multiLoad;
                return this;
            }

            /**
             * <p>Associates updates of the same module based on the current request and <code>sourceSeq</code>. A new complete snapshot replaces the old snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p>thinking-1</p>
             */
            public Builder sourceSeq(String sourceSeq) {
                this.sourceSeq = sourceSeq;
                return this;
            }

            /**
             * <p>The process module type, such as <code>bar_thinking</code>, <code>bar_tool</code>, <code>bar_think_finish</code>, <code>bar_ref_source_inline</code>, or <code>bar_image_inline</code>. Select the display component based on the actual type.</p>
             * 
             * <strong>example:</strong>
             * <p>bar_thinking</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public MetaData build() {
                return new MetaData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private Object content;

        @com.aliyun.core.annotation.NameInMap("metaData")
        private MetaData metaData;

        @com.aliyun.core.annotation.NameInMap("mimeType")
        private String mimeType;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Messages(Builder builder) {
            this.content = builder.content;
            this.metaData = builder.metaData;
            this.mimeType = builder.mimeType;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public Object getContent() {
            return this.content;
        }

        /**
         * @return metaData
         */
        public MetaData getMetaData() {
            return this.metaData;
        }

        /**
         * @return mimeType
         */
        public String getMimeType() {
            return this.mimeType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Object content; 
            private MetaData metaData; 
            private String mimeType; 
            private String status; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.content = model.content;
                this.metaData = model.metaData;
                this.mimeType = model.mimeType;
                this.status = model.status;
            } 

            /**
             * <p>The optional polymorphic content, parsed based on <code>mimeType</code>. The <code>multi_load/iframe</code> content is usually a cumulative text snapshot, and subsequent frames update the current content. Process and card messages are handled according to their respective types. Do not force-cast any <code>content</code> to a string.</p>
             * 
             * <strong>example:</strong>
             * <p>Image as follows [(image_waterfall_1)]</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The optional and extensible message metadata. Body messages can provide cards through <code>multiLoad</code>. Process messages can include <code>sourceSeq</code>, <code>type</code>, <code>barTitle</code>, and <code>content</code> based on the type, which are used to associate and display the corresponding content.</p>
             */
            public Builder metaData(MetaData metaData) {
                this.metaData = metaData;
                return this;
            }

            /**
             * <p>The message type. Parse the body, progress, and optional signals and follow-up questions based on this value. For common types, refer to the integration guide.</p>
             * 
             * <strong>example:</strong>
             * <p>multi_load/iframe</p>
             */
            public Builder mimeType(String mimeType) {
                this.mimeType = mimeType;
                return this;
            }

            /**
             * <p>The optional message status, such as <code>processing</code> or <code>complete</code>. The <code>complete</code> status only ends this message and does not replace the SSE <code>event:complete</code>. Neither HTTP 200 nor a single message <code>complete</code> status is sufficient to determine the success of the entire stream.</p>
             * 
             * <strong>example:</strong>
             * <p>complete</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("debug")
        private Object debug;

        @com.aliyun.core.annotation.NameInMap("extraInfo")
        private ExtraInfo extraInfo;

        @com.aliyun.core.annotation.NameInMap("messages")
        private java.util.List<Messages> messages;

        private Data(Builder builder) {
            this.debug = builder.debug;
            this.extraInfo = builder.extraInfo;
            this.messages = builder.messages;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return debug
         */
        public Object getDebug() {
            return this.debug;
        }

        /**
         * @return extraInfo
         */
        public ExtraInfo getExtraInfo() {
            return this.extraInfo;
        }

        /**
         * @return messages
         */
        public java.util.List<Messages> getMessages() {
            return this.messages;
        }

        public static final class Builder {
            private Object debug; 
            private ExtraInfo extraInfo; 
            private java.util.List<Messages> messages; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.debug = model.debug;
                this.extraInfo = model.extraInfo;
                this.messages = model.messages;
            } 

            /**
             * <p>The optional business debugging information, which can be omitted or null. It may contain <code>intentLabel</code> in supported joint debugging scenarios. Read the specific structure and return timing based on the actual response.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;intentLabel&quot;:&quot;image_search&quot;}</p>
             */
            public Builder debug(Object debug) {
                this.debug = debug;
                return this;
            }

            /**
             * <p>The optional extended information attached to the business response. <code>inputResources</code> is an array of processing results for the input resources in the current round. Elements may contain <code>contentIndex</code>, <code>type</code>, <code>resourceId</code>, <code>url</code>, and <code>fileName</code>. <code>contentIndex</code> is the zero-based index of the original message <code>content</code> array, and text blocks are also counted.</p>
             */
            public Builder extraInfo(ExtraInfo extraInfo) {
                this.extraInfo = extraInfo;
                return this;
            }

            /**
             * <p>The optional array that may contain multiple body, process, or card messages. The <code>multi_load/iframe</code> text is a cumulative snapshot. Do not repeatedly concatenate the full text of each frame. Do not always fetch only <code>messages[0]</code>.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatResponseBody} extends {@link TeaModel}
     *
     * <p>ChatResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private Object code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        private Error(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
            this.requestId = builder.requestId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Error create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public Object getCode() {
            return this.code;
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
            private Object code; 
            private String message; 
            private String requestId; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.code = model.code;
                this.message = model.message;
                this.requestId = model.requestId;
            } 

            /**
             * <p>The optional error code, which can be a string or a number, indicating the specific error type of the service or agent. Programs should make judgments based on <code>code</code> rather than relying on the full text of <code>message</code>. A numeric business code of 500 does not necessarily mean the HTTP status is 500.</p>
             * 
             * <strong>example:</strong>
             * <p>INVALID_REQUEST</p>
             */
            public Builder code(Object code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The description text of the business error.</p>
             * 
             * <strong>example:</strong>
             * <p>Invalid request parameters</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The business request correlation ID for failed calls, used to troubleshoot issues.</p>
             * 
             * <strong>example:</strong>
             * <p>req-example-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
}
