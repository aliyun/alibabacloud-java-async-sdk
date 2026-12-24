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
 * {@link CreateMediaConvertTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateMediaConvertTaskRequest</p>
 */
public class CreateMediaConvertTaskRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlignmentIndex")
    private Integer alignmentIndex;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CredentialConfig")
    private CredentialConfig credentialConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Notification")
    private Notification notification;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sources")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Sources> sources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.Map<String, ?> tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetGroups")
    private java.util.List<TargetGroups> targetGroups;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Targets")
    private java.util.List<Targets> targets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private CreateMediaConvertTaskRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alignmentIndex = builder.alignmentIndex;
        this.credentialConfig = builder.credentialConfig;
        this.notification = builder.notification;
        this.projectName = builder.projectName;
        this.sources = builder.sources;
        this.tags = builder.tags;
        this.targetGroups = builder.targetGroups;
        this.targets = builder.targets;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMediaConvertTaskRequest create() {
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
     * @return alignmentIndex
     */
    public Integer getAlignmentIndex() {
        return this.alignmentIndex;
    }

    /**
     * @return credentialConfig
     */
    public CredentialConfig getCredentialConfig() {
        return this.credentialConfig;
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
     * @return sources
     */
    public java.util.List<Sources> getSources() {
        return this.sources;
    }

    /**
     * @return tags
     */
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    /**
     * @return targetGroups
     */
    public java.util.List<TargetGroups> getTargetGroups() {
        return this.targetGroups;
    }

    /**
     * @return targets
     */
    public java.util.List<Targets> getTargets() {
        return this.targets;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<CreateMediaConvertTaskRequest, Builder> {
        private String regionId; 
        private Integer alignmentIndex; 
        private CredentialConfig credentialConfig; 
        private Notification notification; 
        private String projectName; 
        private java.util.List<Sources> sources; 
        private java.util.Map<String, ?> tags; 
        private java.util.List<TargetGroups> targetGroups; 
        private java.util.List<Targets> targets; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(CreateMediaConvertTaskRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alignmentIndex = request.alignmentIndex;
            this.credentialConfig = request.credentialConfig;
            this.notification = request.notification;
            this.projectName = request.projectName;
            this.sources = request.sources;
            this.tags = request.tags;
            this.targetGroups = request.targetGroups;
            this.targets = request.targets;
            this.userData = request.userData;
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
         * <p>The index of the primary media file in the concatenation list during media concatenation. The primary media file provides the default transcoding parameters such as resolution and frame rate in Video and Audio. Default value: 0, which aligns with the first media file in the concatenation list.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder alignmentIndex(Integer alignmentIndex) {
            this.putQueryParameter("AlignmentIndex", alignmentIndex);
            this.alignmentIndex = alignmentIndex;
            return this;
        }

        /**
         * <p><strong>Leave this parameter empty unless otherwise required.</strong></p>
         * <p>The chained authorization configurations. For more information, see <a href="https://help.aliyun.com/document_detail/465340.html">Use chained authorization to access resources of other entities</a>.</p>
         */
        public Builder credentialConfig(CredentialConfig credentialConfig) {
            String credentialConfigShrink = shrink(credentialConfig, "CredentialConfig", "json");
            this.putQueryParameter("CredentialConfig", credentialConfigShrink);
            this.credentialConfig = credentialConfig;
            return this;
        }

        /**
         * <p>The message notification configurations. For more information, click Notification. For the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>.</p>
         */
        public Builder notification(Notification notification) {
            String notificationShrink = shrink(notification, "Notification", "json");
            this.putQueryParameter("Notification", notificationShrink);
            this.notification = notification;
            return this;
        }

        /**
         * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("ProjectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The list of media files. If the list contains more than one element, the concatenation feature is enabled. The concatenation order is the same as the order of the input video file URIs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder sources(java.util.List<Sources> sources) {
            String sourcesShrink = shrink(sources, "Sources", "json");
            this.putQueryParameter("Sources", sourcesShrink);
            this.sources = sources;
            return this;
        }

        /**
         * <p>The custom tags used to search and filter asynchronous tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;test&quot;:&quot;val1&quot;}</p>
         */
        public Builder tags(java.util.Map<String, ?> tags) {
            String tagsShrink = shrink(tags, "Tags", "json");
            this.putQueryParameter("Tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The list of media packaging tasks. Input media files are converted and packaged into HLS outputs. Each TargetGroup corresponds to an HLS Master Playlist. Multiple tasks can be configured.</p>
         */
        public Builder targetGroups(java.util.List<TargetGroups> targetGroups) {
            String targetGroupsShrink = shrink(targetGroups, "TargetGroups", "json");
            this.putQueryParameter("TargetGroups", targetGroupsShrink);
            this.targetGroups = targetGroups;
            return this;
        }

        /**
         * <p>The list of media processing tasks. Multiple tasks can be configured.</p>
         */
        public Builder targets(java.util.List<Targets> targets) {
            String targetsShrink = shrink(targets, "Targets", "json");
            this.putQueryParameter("Targets", targetsShrink);
            this.targets = targets;
            return this;
        }

        /**
         * <p>The custom user information. This information is returned in asynchronous message notifications to help you associate and process message notifications in your system. Maximum length: 2048 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ID&quot;: &quot;testuid&quot;,&quot;Name&quot;: &quot;test-user&quot;,&quot;Avatar&quot;: &quot;<a href="http://test.com/testuid%22%7D">http://test.com/testuid&quot;}</a></p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public CreateMediaConvertTaskRequest build() {
            return new CreateMediaConvertTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class Subtitles extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("TimeOffset")
        private Double timeOffset;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        private Subtitles(Builder builder) {
            this.language = builder.language;
            this.timeOffset = builder.timeOffset;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Subtitles create() {
            return builder().build();
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return timeOffset
         */
        public Double getTimeOffset() {
            return this.timeOffset;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private String language; 
            private Double timeOffset; 
            private String URI; 

            private Builder() {
            } 

            private Builder(Subtitles model) {
                this.language = model.language;
                this.timeOffset = model.timeOffset;
                this.URI = model.URI;
            } 

            /**
             * <p>The subtitle language. The reference standard is ISO 639-2. Default value: empty.</p>
             * 
             * <strong>example:</strong>
             * <p>eng</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * <p>The subtitle delay time, in seconds. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>10.5</p>
             */
            public Builder timeOffset(Double timeOffset) {
                this.timeOffset = timeOffset;
                return this;
            }

            /**
             * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same area as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.
             * Supported subtitle formats: srt, vtt, mov_text, ass, dvd_sub, and pgs.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test-object</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public Subtitles build() {
                return new Subtitles(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class Sources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlignMode")
        private String alignMode;

        @com.aliyun.core.annotation.NameInMap("Attached")
        private Boolean attached;

        @com.aliyun.core.annotation.NameInMap("DisableAudio")
        private Boolean disableAudio;

        @com.aliyun.core.annotation.NameInMap("DisableVideo")
        private Boolean disableVideo;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Double startTime;

        @com.aliyun.core.annotation.NameInMap("Subtitles")
        private java.util.List<Subtitles> subtitles;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        private Sources(Builder builder) {
            this.alignMode = builder.alignMode;
            this.attached = builder.attached;
            this.disableAudio = builder.disableAudio;
            this.disableVideo = builder.disableVideo;
            this.duration = builder.duration;
            this.startTime = builder.startTime;
            this.subtitles = builder.subtitles;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sources create() {
            return builder().build();
        }

        /**
         * @return alignMode
         */
        public String getAlignMode() {
            return this.alignMode;
        }

        /**
         * @return attached
         */
        public Boolean getAttached() {
            return this.attached;
        }

        /**
         * @return disableAudio
         */
        public Boolean getDisableAudio() {
            return this.disableAudio;
        }

        /**
         * @return disableVideo
         */
        public Boolean getDisableVideo() {
            return this.disableVideo;
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return startTime
         */
        public Double getStartTime() {
            return this.startTime;
        }

        /**
         * @return subtitles
         */
        public java.util.List<Subtitles> getSubtitles() {
            return this.subtitles;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private String alignMode; 
            private Boolean attached; 
            private Boolean disableAudio; 
            private Boolean disableVideo; 
            private Double duration; 
            private Double startTime; 
            private java.util.List<Subtitles> subtitles; 
            private String URI; 

            private Builder() {
            } 

            private Builder(Sources model) {
                this.alignMode = model.alignMode;
                this.attached = model.attached;
                this.disableAudio = model.disableAudio;
                this.disableVideo = model.disableVideo;
                this.duration = model.duration;
                this.startTime = model.startTime;
                this.subtitles = model.subtitles;
                this.URI = model.URI;
            } 

            /**
             * <p>The alignment policy for adding audio and video streams. Valid values:</p>
             * <ul>
             * <li>false (default): No alignment.</li>
             * <li>loop: Loops audio and video content for alignment.</li>
             * <li>pad: Aligns video by padding silent frames and black frames.<blockquote>
             * <ul>
             * <li>This parameter is valid only when the Attached parameter is set to true.</li>
             * </ul>
             * </blockquote>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder alignMode(String alignMode) {
                this.alignMode = alignMode;
                return this;
            }

            /**
             * <p>Specifies whether to add the current source media file as a synchronously played audio or video stream to the output media file. Default value: false.</p>
             * <blockquote>
             * <ul>
             * <li>The Attached parameter of the source pointed to by the AlignmentIndex parameter cannot be set to true.</li>
             * </ul>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder attached(Boolean attached) {
                this.attached = attached;
                return this;
            }

            /**
             * <p>Specifies whether to disable the audio in the source media file. Valid values:</p>
             * <ul>
             * <li>true: Disabled.</li>
             * <li>false (default): Not disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder disableAudio(Boolean disableAudio) {
                this.disableAudio = disableAudio;
                return this;
            }

            /**
             * <p>Specifies whether to disable the video in the source media file. Valid values:</p>
             * <ul>
             * <li>true: Disabled.</li>
             * <li>false (default): Not disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder disableVideo(Boolean disableVideo) {
                this.disableVideo = disableVideo;
                return this;
            }

            /**
             * <p>The duration of media transcoding, in seconds. Default value: 0, which indicates transcoding until the end of the video.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The start time of media transcoding, in seconds. Valid values:</p>
             * <ul>
             * <li>0 (default): Transcoding starts from the beginning of the media.</li>
             * <li>n (greater than 0): Transcoding starts n seconds after the beginning of the media.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder startTime(Double startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The list of subtitles to add. Default value: empty.</p>
             */
            public Builder subtitles(java.util.List<Subtitles> subtitles) {
                this.subtitles = subtitles;
                return this;
            }

            /**
             * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same area as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test-object</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public Sources build() {
                return new Sources(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class Segment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("Format")
        private String format;

        @com.aliyun.core.annotation.NameInMap("StartNumber")
        private Integer startNumber;

        private Segment(Builder builder) {
            this.duration = builder.duration;
            this.format = builder.format;
            this.startNumber = builder.startNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Segment create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return startNumber
         */
        public Integer getStartNumber() {
            return this.startNumber;
        }

        public static final class Builder {
            private Double duration; 
            private String format; 
            private Integer startNumber; 

            private Builder() {
            } 

            private Builder(Segment model) {
                this.duration = model.duration;
                this.format = model.format;
                this.startNumber = model.startNumber;
            } 

            /**
             * <p>The segment duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The media packaging format. Only hls is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>hls</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The start number of segments. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder startNumber(Integer startNumber) {
                this.startNumber = startNumber;
                return this;
            }

            public Segment build() {
                return new Segment(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class TargetGroupsTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Audio")
        private TargetAudio audio;

        @com.aliyun.core.annotation.NameInMap("Container")
        private String container;

        @com.aliyun.core.annotation.NameInMap("Segment")
        private Segment segment;

        @com.aliyun.core.annotation.NameInMap("Speed")
        private Float speed;

        @com.aliyun.core.annotation.NameInMap("StripMetadata")
        private Boolean stripMetadata;

        @com.aliyun.core.annotation.NameInMap("Subtitle")
        private TargetSubtitle subtitle;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        @com.aliyun.core.annotation.NameInMap("Video")
        private TargetVideo video;

        private TargetGroupsTargets(Builder builder) {
            this.audio = builder.audio;
            this.container = builder.container;
            this.segment = builder.segment;
            this.speed = builder.speed;
            this.stripMetadata = builder.stripMetadata;
            this.subtitle = builder.subtitle;
            this.URI = builder.URI;
            this.video = builder.video;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetGroupsTargets create() {
            return builder().build();
        }

        /**
         * @return audio
         */
        public TargetAudio getAudio() {
            return this.audio;
        }

        /**
         * @return container
         */
        public String getContainer() {
            return this.container;
        }

        /**
         * @return segment
         */
        public Segment getSegment() {
            return this.segment;
        }

        /**
         * @return speed
         */
        public Float getSpeed() {
            return this.speed;
        }

        /**
         * @return stripMetadata
         */
        public Boolean getStripMetadata() {
            return this.stripMetadata;
        }

        /**
         * @return subtitle
         */
        public TargetSubtitle getSubtitle() {
            return this.subtitle;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        /**
         * @return video
         */
        public TargetVideo getVideo() {
            return this.video;
        }

        public static final class Builder {
            private TargetAudio audio; 
            private String container; 
            private Segment segment; 
            private Float speed; 
            private Boolean stripMetadata; 
            private TargetSubtitle subtitle; 
            private String URI; 
            private TargetVideo video; 

            private Builder() {
            } 

            private Builder(TargetGroupsTargets model) {
                this.audio = model.audio;
                this.container = model.container;
                this.segment = model.segment;
                this.speed = model.speed;
                this.stripMetadata = model.stripMetadata;
                this.subtitle = model.subtitle;
                this.URI = model.URI;
                this.video = model.video;
            } 

            /**
             * <p>The audio processing parameter settings.</p>
             * <blockquote>
             * <p>Notice: If Audio is empty, the first audio stream (if any) is directly copied to the output file.
             * </notice></p>
             * </blockquote>
             */
            public Builder audio(TargetAudio audio) {
                this.audio = audio;
                return this;
            }

            /**
             * <p>The packaging container type. Only mp4 and ts are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder container(String container) {
                this.container = container;
                return this;
            }

            /**
             * <p>The media packaging configurations.</p>
             */
            public Builder segment(Segment segment) {
                this.segment = segment;
                return this;
            }

            /**
             * <p>The media playback speed setting. Valid values: [0.5, 1.0]. Default value: 1.0.</p>
             * <blockquote>
             * <p>The ratio of the default playback speed of the transcoded media file to that of the source media file. This is not speed-adjusted transcoding.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder speed(Float speed) {
                this.speed = speed;
                return this;
            }

            /**
             * <p>Specifies whether to remove metadata. Default value: false.</p>
             */
            public Builder stripMetadata(Boolean stripMetadata) {
                this.stripMetadata = stripMetadata;
                return this;
            }

            /**
             * <p>The subtitle processing parameter settings. </p>
             * <blockquote>
             * <p>Notice: You must use the Subtitle.ExtractSubtitle parameter to package subtitle streams. The Subtitle.ExtractSubtitle.URI must be in the same directory as TargetGroups.URI or in its subdirectory. Subtitle.ExtractSubtitle.Format must be set to vtt. You only need to configure this in one Target to package all subtitle streams.</p>
             * </blockquote>
             */
            public Builder subtitle(TargetSubtitle subtitle) {
                this.subtitle = subtitle;
                return this;
            }

            /**
             * <p>The OSS address of the HLS Media Playlist file output by the packaging subtask.</p>
             * <blockquote>
             * <p>Notice: This URI must be in the same directory as or a subdirectory of TargetGroups.URI.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test-target-object.mp4</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            /**
             * <p>The video processing parameter settings.</p>
             * <blockquote>
             * <p>Notice: If Video is empty, the first video stream (if any) is directly copied to the output file.
             * </notice></p>
             * </blockquote>
             */
            public Builder video(TargetVideo video) {
                this.video = video;
                return this;
            }

            public TargetGroupsTargets build() {
                return new TargetGroupsTargets(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class TargetGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Targets")
        private java.util.List<TargetGroupsTargets> targets;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        private TargetGroups(Builder builder) {
            this.targets = builder.targets;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetGroups create() {
            return builder().build();
        }

        /**
         * @return targets
         */
        public java.util.List<TargetGroupsTargets> getTargets() {
            return this.targets;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        public static final class Builder {
            private java.util.List<TargetGroupsTargets> targets; 
            private String URI; 

            private Builder() {
            } 

            private Builder(TargetGroups model) {
                this.targets = model.targets;
                this.URI = model.URI;
            } 

            /**
             * <p>The list of media packaging subtasks. Each Target corresponds to a variant stream (#EXT-X-STREAM-INF) in the HLS Master Playlist and generates the corresponding HLS Media Playlist.</p>
             */
            public Builder targets(java.util.List<TargetGroupsTargets> targets) {
                this.targets = targets;
                return this;
            }

            /**
             * <p>The OSS address of the HLS Master Playlist file output by the packaging task.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test-object/master.m3u8</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            public TargetGroups build() {
                return new TargetGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class AttachedPicture extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Stream")
        private java.util.List<Integer> stream;

        private AttachedPicture(Builder builder) {
            this.stream = builder.stream;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttachedPicture create() {
            return builder().build();
        }

        /**
         * @return stream
         */
        public java.util.List<Integer> getStream() {
            return this.stream;
        }

        public static final class Builder {
            private java.util.List<Integer> stream; 

            private Builder() {
            } 

            private Builder(AttachedPicture model) {
                this.stream = model.stream;
            } 

            /**
             * <p>The list of index numbers of the source file cover images to be processed. A null value (default) indicates that no cover images are retained. An index number of -1 indicates that all cover images are retained. </p>
             * <ul>
             * <li>Example: [0,1] processes the cover images with index numbers 0 and 1; [1] processes the cover image with index number 1; [-1] processes all cover images.</li>
             * </ul>
             * <blockquote>
             * <p>Only cover images with existing index numbers are processed. If the cover image corresponding to an index number does not exist, the index number is ignored.</p>
             * </blockquote>
             */
            public Builder stream(java.util.List<Integer> stream) {
                this.stream = stream;
                return this;
            }

            public AttachedPicture build() {
                return new AttachedPicture(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Stream")
        private java.util.List<Integer> stream;

        private Data(Builder builder) {
            this.stream = builder.stream;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return stream
         */
        public java.util.List<Integer> getStream() {
            return this.stream;
        }

        public static final class Builder {
            private java.util.List<Integer> stream; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.stream = model.stream;
            } 

            /**
             * <p>The list of index numbers of the source file data streams to be processed. A null value (default) indicates that no data streams are retained. An index number of -1 indicates that all data streams are retained.</p>
             * <ul>
             * <li>Example: [0,1] processes the data streams with index numbers 0 and 1; [1] processes the data stream with index number 1; [-1] processes all data streams.</li>
             * </ul>
             * <blockquote>
             * <p>Only data streams with existing index numbers are processed. If the data stream corresponding to an index number does not exist, the index number is ignored.</p>
             * </blockquote>
             */
            public Builder stream(java.util.List<Integer> stream) {
                this.stream = stream;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class TargetsSegment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("Format")
        private String format;

        @com.aliyun.core.annotation.NameInMap("StartNumber")
        private Integer startNumber;

        private TargetsSegment(Builder builder) {
            this.duration = builder.duration;
            this.format = builder.format;
            this.startNumber = builder.startNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetsSegment create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        /**
         * @return startNumber
         */
        public Integer getStartNumber() {
            return this.startNumber;
        }

        public static final class Builder {
            private Double duration; 
            private String format; 
            private Integer startNumber; 

            private Builder() {
            } 

            private Builder(TargetsSegment model) {
                this.duration = model.duration;
                this.format = model.format;
                this.startNumber = model.startNumber;
            } 

            /**
             * <p>The segment length, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The media segmentation format. Valid values:</p>
             * <ul>
             * <li>hls</li>
             * <li>dash</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>hls</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            /**
             * <p>The start number. This parameter is supported only for hls. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder startNumber(Integer startNumber) {
                this.startNumber = startNumber;
                return this;
            }

            public TargetsSegment build() {
                return new TargetsSegment(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMediaConvertTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateMediaConvertTaskRequest</p>
     */
    public static class Targets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttachedPicture")
        private AttachedPicture attachedPicture;

        @com.aliyun.core.annotation.NameInMap("Audio")
        private TargetAudio audio;

        @com.aliyun.core.annotation.NameInMap("Container")
        private String container;

        @com.aliyun.core.annotation.NameInMap("Data")
        private Data data;

        @com.aliyun.core.annotation.NameInMap("Image")
        private TargetImage image;

        @com.aliyun.core.annotation.NameInMap("Segment")
        private TargetsSegment segment;

        @com.aliyun.core.annotation.NameInMap("Speed")
        private Float speed;

        @com.aliyun.core.annotation.NameInMap("StripMetadata")
        private Boolean stripMetadata;

        @com.aliyun.core.annotation.NameInMap("Subtitle")
        private TargetSubtitle subtitle;

        @com.aliyun.core.annotation.NameInMap("URI")
        private String URI;

        @com.aliyun.core.annotation.NameInMap("Video")
        private TargetVideo video;

        private Targets(Builder builder) {
            this.attachedPicture = builder.attachedPicture;
            this.audio = builder.audio;
            this.container = builder.container;
            this.data = builder.data;
            this.image = builder.image;
            this.segment = builder.segment;
            this.speed = builder.speed;
            this.stripMetadata = builder.stripMetadata;
            this.subtitle = builder.subtitle;
            this.URI = builder.URI;
            this.video = builder.video;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Targets create() {
            return builder().build();
        }

        /**
         * @return attachedPicture
         */
        public AttachedPicture getAttachedPicture() {
            return this.attachedPicture;
        }

        /**
         * @return audio
         */
        public TargetAudio getAudio() {
            return this.audio;
        }

        /**
         * @return container
         */
        public String getContainer() {
            return this.container;
        }

        /**
         * @return data
         */
        public Data getData() {
            return this.data;
        }

        /**
         * @return image
         */
        public TargetImage getImage() {
            return this.image;
        }

        /**
         * @return segment
         */
        public TargetsSegment getSegment() {
            return this.segment;
        }

        /**
         * @return speed
         */
        public Float getSpeed() {
            return this.speed;
        }

        /**
         * @return stripMetadata
         */
        public Boolean getStripMetadata() {
            return this.stripMetadata;
        }

        /**
         * @return subtitle
         */
        public TargetSubtitle getSubtitle() {
            return this.subtitle;
        }

        /**
         * @return URI
         */
        public String getURI() {
            return this.URI;
        }

        /**
         * @return video
         */
        public TargetVideo getVideo() {
            return this.video;
        }

        public static final class Builder {
            private AttachedPicture attachedPicture; 
            private TargetAudio audio; 
            private String container; 
            private Data data; 
            private TargetImage image; 
            private TargetsSegment segment; 
            private Float speed; 
            private Boolean stripMetadata; 
            private TargetSubtitle subtitle; 
            private String URI; 
            private TargetVideo video; 

            private Builder() {
            } 

            private Builder(Targets model) {
                this.attachedPicture = model.attachedPicture;
                this.audio = model.audio;
                this.container = model.container;
                this.data = model.data;
                this.image = model.image;
                this.segment = model.segment;
                this.speed = model.speed;
                this.stripMetadata = model.stripMetadata;
                this.subtitle = model.subtitle;
                this.URI = model.URI;
                this.video = model.video;
            } 

            /**
             * <p>The cover image retention configurations. By default, cover images are not retained.</p>
             * <blockquote>
             * <p>Notice: Cover images can be retained only when Container is set to mp4 or mkv.</p>
             * </blockquote>
             */
            public Builder attachedPicture(AttachedPicture attachedPicture) {
                this.attachedPicture = attachedPicture;
                return this;
            }

            /**
             * <p>The audio processing parameter settings.</p>
             * <blockquote>
             * <p>Notice: If Audio is empty, the first audio stream (if any) is directly copied to the output file.
             * </notice></p>
             * </blockquote>
             */
            public Builder audio(TargetAudio audio) {
                this.audio = audio;
                return this;
            }

            /**
             * <p>The media container type. Valid values:</p>
             * <ul>
             * <li>Audio and video containers: mp4, mkv, mov, asf, avi, mxf, ts, and flv.</li>
             * <li>Audio containers: mp3, aac, flac, oga, ac3, and opus.<blockquote>
             * <p>Notice: The Container and URI parameters must be set at the same time. If you only extract subtitles, extract frames, generate sprite images, or convert media to animated images, you must set both Container and URI to null. In this case, parameters such as Segment, Video, Audio, and Speed are invalid.
             * </notice></p>
             * </blockquote>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder container(String container) {
                this.container = container;
                return this;
            }

            /**
             * <p>The data stream retention configurations. By default, data streams are not retained.</p>
             * <blockquote>
             * <p>Notice: Data streams can be retained only when Container is set to mp4.</p>
             * </blockquote>
             */
            public Builder data(Data data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The parameter settings for frame capture, sprite snapshot capture, and animated image generation.</p>
             */
            public Builder image(TargetImage image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The media segmentation settings. By default, segmentation is not performed.</p>
             */
            public Builder segment(TargetsSegment segment) {
                this.segment = segment;
                return this;
            }

            /**
             * <p>The media playback speed setting. Valid values: [0.5, 1.0]. Default value: 1.0.</p>
             * <blockquote>
             * <p>The ratio of the default playback speed of the transcoded media file to that of the source media file. This is not speed-adjusted transcoding.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder speed(Float speed) {
                this.speed = speed;
                return this;
            }

            /**
             * <p>Specifies whether to remove metadata such as <code>title</code> and <code>album</code> from the media file. Default value: false.</p>
             */
            public Builder stripMetadata(Boolean stripMetadata) {
                this.stripMetadata = stripMetadata;
                return this;
            }

            /**
             * <p>The subtitle processing parameter settings.</p>
             * <blockquote>
             * <p>Notice: If Subtitle is empty, the first subtitle stream (if any) is directly copied to the output file.
             * </notice></p>
             * </blockquote>
             */
            public Builder subtitle(TargetSubtitle subtitle) {
                this.subtitle = subtitle;
                return this;
            }

            /**
             * <p>The OSS URL of the media transcoding output file.</p>
             * <p>The OSS URL format is <code>oss://${Bucket}/${Object}</code>, where <code>${Bucket}</code> is the name of the OSS bucket in the same region as the current project, and <code>${Object}</code> is the full path of the file including the file extension.</p>
             * <ul>
             * <li>If <strong>URI</strong> has file name extension, the OSS URL of the transcoded media file is the same as <strong>URI</strong>. If multiple output files are generated, they may overwrite each other.</li>
             * <li>If <strong>URI</strong> does not have file name extension, the OSS URL of the transcoded media file is determined by the <strong>URI</strong>, <strong>Container</strong>, and <strong>Segment</strong> parameters. For example, if <strong>URI</strong> is <code>oss://examplebucket/outputVideo</code>:<ul>
             * <li>If <strong>Container</strong> is <code>mp4</code> and <strong>Segment</strong> is empty, the OSS URL of the generated media file is <code>oss://examplebucket/outputVideo.mp4</code>.</li>
             * <li>If <strong>Container</strong> is <code>ts</code> and <strong>Format</strong> in <strong>Segment</strong> is <code>hls</code>, an m3u8 file with the OSS URL <code>oss://examplebucket/outputVideo.m3u8</code> and multiple ts files with the <code>oss://examplebucket/outputVideo</code> prefix are generated.</li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>oss://test-bucket/test-target-object.mp4</p>
             */
            public Builder URI(String URI) {
                this.URI = URI;
                return this;
            }

            /**
             * <p>The video processing parameter settings.</p>
             * <blockquote>
             * <p>Notice: If Video is empty, the first video stream (if any) is directly copied to the output file.
             * </notice></p>
             * </blockquote>
             */
            public Builder video(TargetVideo video) {
                this.video = video;
                return this;
            }

            public Targets build() {
                return new Targets(this);
            } 

        } 

    }
}
